package com.auditive.com.playback

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.Outline
import android.graphics.PixelFormat
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.provider.Settings
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.ViewOutlineProvider
import android.view.WindowManager
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import com.auditive.com.R
import com.auditive.com.data.lyrics.LyricLine
import com.auditive.com.data.lyrics.LyricsResult
import com.auditive.com.util.AppVisibility
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlin.math.abs
import kotlin.math.roundToInt

/**
 * Floating "dynamic island" now-playing pill, drawn over other apps through
 * [WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY] while the playback
 * service is alive.
 *
 * The pill shows artwork, title/artist and transport controls. Tapping it
 * expands a card with a seek bar, a stop button and the tail of the synced
 * lyric line being sung. It is only attached while a track is active, the app
 * is not visible ([AppVisibility]) and the user granted the overlay
 * permission; a paused track keeps the pill for [PAUSE_GRACE_MS].
 */
internal class NowPlayingOverlay(private val service: MusicPlaybackService) {

    private val context: Context = service
    private val windowManager = context.getSystemService(Context.WINDOW_SERVICE) as? WindowManager
    private val handler = Handler(Looper.getMainLooper())
    private val preferences =
        context.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE)

    private var root: View? = null
    private var params: WindowManager.LayoutParams? = null
    private var views: OverlayViews? = null
    private var lastState: MusicPlayerState? = null
    private var trackKey: String? = null
    private var expanded = false
    private var pausedAt = 0L
    private var userSeeking = false
    private var shownArtwork: Bitmap? = null
    private var lastSeekPosition = -1L
    private var lastLyricAt: Long? = null
    private var permissionPrompted = preferences.getBoolean(KEY_PERMISSION_PROMPTED, false)
    private var lastPermissionCheck = 0L
    private var overlayAllowed = Settings.canDrawOverlays(context)

    private var lyrics: List<LyricLine> = emptyList()
    private var lyricsTrackKey: String? = null
    private var lyricsJob: Job? = null

    private val tick = object : Runnable {
        override fun run() = refresh()
    }

    /** The expanded card folds back to the small pill after a few idle seconds. */
    private val autoCollapse = Runnable {
        if (expanded) {
            expanded = false
            applyExpanded(false, animate = true)
            refresh()
        }
    }

    /** Feeds a playback state snapshot; called for every player tick. */
    fun onState(state: MusicPlayerState) {
        lastState = state
        val now = SystemClock.uptimeMillis()
        val track = state.current
        if (track == null) {
            trackKey = null
            pausedAt = 0L
            resetTrack()
            hide()
            return
        }
        val active = state.isPlaying || state.isBuffering
        val key = track.videoId ?: "${track.title}|${track.artist}"
        if (key != trackKey) {
            trackKey = key
            expanded = false
            pausedAt = if (active) 0L else now
            resetTrack()
            applyExpanded(false, animate = false)
        } else if (active) {
            pausedAt = 0L
        } else if (pausedAt == 0L) {
            pausedAt = now
        }
        refresh()
    }

    /** Drops the floating views; queued lyrics work is cancelled too. */
    fun destroy() {
        handler.removeCallbacksAndMessages(null)
        lyricsJob?.cancel()
        lyricsJob = null
        hide()
        lastState = null
        trackKey = null
        lyrics = emptyList()
    }

    private fun refresh() {
        handler.removeCallbacks(tick)
        val state = lastState ?: return
        val now = SystemClock.uptimeMillis()
        if (state.current == null) {
            hide()
            return
        }
        val pauseActive = pausedAt != 0L && now - pausedAt < PAUSE_GRACE_MS
        val active = state.isPlaying || state.isBuffering || expanded || pauseActive
        if (!active) {
            hide()
            return
        }
        maybePromptPermission(now)
        if (!overlayAllowed) {
            hide()
            return
        }
        if (AppVisibility.isVisible) {
            hide()
            // The player ticker keeps running while playing, but a paused
            // state emits nothing: poll the pause window so leaving the app
            // still shows the pill for the rest of it.
            if (state.isPlaying || state.isBuffering || pauseActive || expanded) {
                handler.postDelayed(tick, TICK_MS)
            }
            return
        }
        if (!ensureAttached()) return
        syncWindowLayout()
        if (expanded) maybeLoadLyrics(state)
        updateViews(state)
        val cadence = if (expanded && (state.isPlaying || state.isBuffering)) {
            EXPANDED_TICK_MS
        } else {
            TICK_MS
        }
        handler.postDelayed(tick, cadence)
    }

    @Suppress("DEPRECATION")
    private fun ensureAttached(): Boolean {
        if (root != null) return true
        if (!overlayAllowed) return false
        val manager = windowManager ?: return false
        val inflated = LayoutInflater.from(context).inflate(R.layout.overlay_now_playing, null)
        val overlayViews = OverlayViews(inflated)
        bind(overlayViews)
        inflated.background = pillBackground(expanded)
        val layoutParams = WindowManager.LayoutParams(
            widthFor(expanded),
            WindowManager.LayoutParams.WRAP_CONTENT,
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
            } else {
                WindowManager.LayoutParams.TYPE_PHONE
            },
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL or
                WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT,
        ).apply {
            gravity = Gravity.TOP or Gravity.CENTER_HORIZONTAL
            y = statusBarHeight() + dp(8)
            // FLAG_LAYOUT_IN_SCREEN covers pre-30; on R+ opt out of system-bar
            // insets explicitly so y above is the only offset.
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) setFitInsetsTypes(0)
        }
        inflated.alpha = 0f
        inflated.translationY = -dp(6).toFloat()
        val added = runCatching { manager.addView(inflated, layoutParams) }.isSuccess
        if (!added) return false
        inflated.animate().alpha(1f).translationY(0f).setDuration(160L).start()
        root = inflated
        params = layoutParams
        views = overlayViews
        applyExpanded(expanded, animate = false)
        return true
    }

    /** Rotation changes the display width and status-bar height under the window. */
    private fun syncWindowLayout() {
        val attached = root ?: return
        val layoutParams = params ?: return
        val width = widthFor(expanded)
        val y = statusBarHeight() + dp(8)
        if (layoutParams.width != width || layoutParams.y != y) {
            layoutParams.width = width
            layoutParams.y = y
            runCatching { windowManager?.updateViewLayout(attached, layoutParams) }
        }
    }

    private fun hide() {
        handler.removeCallbacks(tick)
        val attached = root ?: return
        views?.lyrics?.animate()?.cancel()
        views?.expanded?.animate()?.cancel()
        views = null
        root = null
        params = null
        shownArtwork = null
        userSeeking = false
        lastSeekPosition = -1L
        runCatching { windowManager?.removeViewImmediate(attached) }
    }

    private fun bind(overlayViews: OverlayViews) {
        overlayViews.previous.setOnClickListener { service.musicPlayer.previous() }
        overlayViews.playPause.setOnClickListener { service.musicPlayer.togglePlayPause() }
        overlayViews.next.setOnClickListener { service.musicPlayer.next() }
        overlayViews.repeat.setOnClickListener { service.musicPlayer.cycleRepeatMode() }
        overlayViews.like.setOnClickListener {
            val track = lastState?.current ?: return@setOnClickListener
            service.scope.launch {
                runCatching { service.trackLikeController.toggle(track) }
                lastState?.let(::updateViews)
            }
        }
        overlayViews.stop.setOnClickListener { service.musicPlayer.stopAndClear() }
        overlayViews.header.setOnClickListener { toggleExpanded() }
        val tint = android.content.res.ColorStateList.valueOf(Color.WHITE)
        overlayViews.seek.progressTintList = tint
        overlayViews.seek.thumbTintList = tint
        overlayViews.seek.progressBackgroundTintList =
            android.content.res.ColorStateList.valueOf(SEEK_TRACK_COLOR)
        overlayViews.seek.splitTrack = false
        overlayViews.stop.setColorFilter(Color.WHITE)
        overlayViews.seek.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar, progress: Int, fromUser: Boolean) {
                if (fromUser) setTextIfChanged(overlayViews.position, formatTime(progress.toLong()))
            }

            override fun onStartTrackingTouch(seekBar: SeekBar) {
                userSeeking = true
            }

            override fun onStopTrackingTouch(seekBar: SeekBar) {
                userSeeking = false
                service.musicPlayer.seekTo(seekBar.progress.toLong())
            }
        })
        overlayViews.artwork.clipToOutline = true
        overlayViews.artwork.outlineProvider = object : ViewOutlineProvider() {
            override fun getOutline(view: View, outline: Outline) {
                if (view.width <= 0 || view.height <= 0) {
                    outline.setRect(0, 0, 0, 0)
                } else {
                    outline.setRoundRect(0, 0, view.width, view.height, dp(8).toFloat())
                }
            }
        }
    }

    private fun updateViews(state: MusicPlayerState) {
        val overlayViews = views ?: return
        val track = state.current ?: return
        setTextIfChanged(overlayViews.title, track.title)
        setTextIfChanged(overlayViews.artist, track.artist)
        val playIcon = if (state.isPlaying) R.drawable.ic_wave_strip_pause else R.drawable.ic_wave_strip_play
        if (overlayViews.playPause.tag != playIcon) {
            overlayViews.playPause.tag = playIcon
            overlayViews.playPause.setImageResource(playIcon)
        }
        overlayViews.wave.setPlaying(state.isPlaying)
        val liked = service.trackLikeController.isLiked(track)
        val likeIcon = if (liked) R.drawable.ic_wave_widget_favorite_filled else R.drawable.ic_wave_widget_favorite
        if (overlayViews.like.tag != likeIcon) {
            overlayViews.like.tag = likeIcon
            overlayViews.like.setImageResource(likeIcon)
        }
        val repeatIcon = when (state.repeatMode) {
            androidx.media3.common.Player.REPEAT_MODE_ONE -> R.drawable.ic_repeat_one_on
            androidx.media3.common.Player.REPEAT_MODE_ALL -> R.drawable.ic_repeat_on
            else -> R.drawable.ic_repeat
        }
        if (overlayViews.repeat.tag != repeatIcon) {
            overlayViews.repeat.tag = repeatIcon
            overlayViews.repeat.setImageResource(repeatIcon)
        }
        val artwork = service.artworkBitmap
        if (artwork !== shownArtwork) {
            shownArtwork = artwork
            if (artwork != null && !artwork.isRecycled) {
                overlayViews.artwork.setImageBitmap(artwork)
            } else {
                overlayViews.artwork.setImageResource(R.drawable.ic_wave_widget_music)
            }
        }
        if (expanded) updateProgress(overlayViews, state)
    }

    private fun updateProgress(overlayViews: OverlayViews, state: MusicPlayerState) {
        val duration = (state.durationMs.takeIf { it > 0 } ?: state.current?.durationMs ?: 0L)
            .coerceAtLeast(0L)
        if (userSeeking) {
            setTextIfChanged(overlayViews.remaining, "-" + formatTime((duration - overlayViews.seek.progress).coerceAtLeast(0L)))
            return
        }
        val max = duration.coerceAtMost(Int.MAX_VALUE.toLong()).toInt()
        if (overlayViews.seek.max != max) overlayViews.seek.max = max
        // While the app is in the background the player ticker only emits once
        // a second; read the live playhead so the expanded seek bar moves
        // smoothly between state snapshots.
        val position = if (state.isPlaying) {
            service.musicPlayer.currentPositionMs().coerceAtLeast(0L)
        } else {
            state.positionMs.coerceAtLeast(0L)
        }
        if (lastSeekPosition < 0 || abs(position - lastSeekPosition) >= SEEK_UPDATE_MS) {
            lastSeekPosition = position
            overlayViews.seek.progress = position.coerceAtMost(max.toLong()).toInt()
            setTextIfChanged(overlayViews.position, formatTime(position))
            setTextIfChanged(overlayViews.remaining, "-" + formatTime((duration - position).coerceAtLeast(0L)))
        }
        updateLyric(overlayViews, position)
    }

    private fun updateLyric(overlayViews: OverlayViews, positionMs: Long) {
        val line = lyrics.lastOrNull { it.timeMs <= positionMs && it.text.isNotBlank() }
        if (line?.timeMs == lastLyricAt) return
        lastLyricAt = line?.timeMs
        if (line == null) {
            overlayViews.lyrics.visibility = View.GONE
            return
        }
        val text = line.text.trim().split(WHITESPACE).takeLast(LYRIC_WORDS).joinToString(" ")
        overlayViews.lyrics.animate().cancel()
        overlayViews.lyrics.text = text
        overlayViews.lyrics.visibility = View.VISIBLE
        overlayViews.lyrics.alpha = 0f
        overlayViews.lyrics.translationY = dp(4).toFloat()
        overlayViews.lyrics.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(LYRIC_ANIMATION_MS)
            .start()
    }

    private fun toggleExpanded() {
        expanded = !expanded
        if (expanded) lastSeekPosition = -1L
        applyExpanded(expanded, animate = true)
        refresh()
    }

    private fun applyExpanded(value: Boolean, animate: Boolean) {
        val overlayViews = views ?: return
        val attached = root ?: return
        val layoutParams = params ?: return
        overlayViews.expanded.visibility = if (value) View.VISIBLE else View.GONE
        handler.removeCallbacks(autoCollapse)
        if (value) handler.postDelayed(autoCollapse, AUTO_COLLAPSE_MS)
        if (!value) overlayViews.expanded.animate().cancel()
        (attached.background as? GradientDrawable)?.cornerRadius = dp(if (value) 22 else 18).toFloat()
        layoutParams.width = widthFor(value)
        runCatching { windowManager?.updateViewLayout(attached, layoutParams) }
        if (value && animate) {
            overlayViews.expanded.alpha = 0f
            overlayViews.expanded.translationY = -dp(6).toFloat()
            overlayViews.expanded.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(EXPAND_ANIMATION_MS)
                .start()
        }
    }

    private fun maybePromptPermission(now: Long) {
        if (now - lastPermissionCheck < PERMISSION_CHECK_MS) return
        lastPermissionCheck = now
        overlayAllowed = Settings.canDrawOverlays(context)
        if (overlayAllowed || permissionPrompted) return
        // A background service cannot launch the Settings screen (Android 10+
        // blocks background activity starts), so ask while a screen is up.
        if (!AppVisibility.isVisible) return
        promptPermissionOnce()
    }

    private fun promptPermissionOnce() {
        if (permissionPrompted) return
        permissionPrompted = true
        preferences.edit().putBoolean(KEY_PERMISSION_PROMPTED, true).apply()
        Toast.makeText(context, R.string.overlay_permission_hint, Toast.LENGTH_LONG).show()
        val intent = Intent(
            Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
            Uri.parse("package:${context.packageName}"),
        ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        runCatching { context.startActivity(intent) }
    }

    private fun maybeLoadLyrics(state: MusicPlayerState) {
        val track = state.current ?: return
        val key = track.videoId ?: "${track.title}|${track.artist}"
        if (lyricsTrackKey == key) return
        loadLyrics(track, state.durationMs)
    }

    private fun loadLyrics(track: PlayableTrack, durationMs: Long) {
        val key = track.videoId ?: "${track.title}|${track.artist}"
        lyricsTrackKey = key
        lyricsJob?.cancel()
        lyrics = emptyList()
        lastLyricAt = null
        lyricsJob = service.scope.launch {
            val result = try {
                service.lyricsRepository.getLyrics(
                    title = track.title,
                    artist = track.artist,
                    album = track.album,
                    durationSeconds = (durationMs.takeIf { it > 0 } ?: track.durationMs)
                        ?.let { (it / 1000).toInt() },
                    wordByWord = false,
                    videoId = track.videoId,
                    localLrcPath = com.auditive.com.data.generate.LocalAudioFormats
                        .importedPathOrNull(track.playbackUrl)
                        ?.let(com.auditive.com.data.generate.LocalAudioFormats::lrcPathFor),
                )
            } catch (cancellation: kotlinx.coroutines.CancellationException) {
                throw cancellation
            } catch (ignored: Exception) {
                null
            } as? LyricsResult.Success
            if (lyricsTrackKey == key) {
                lyrics = result?.takeIf { it.isSynced && !it.isInstrumental }
                    ?.lines
                    ?.filter { it.timeMs >= 0 }
                    ?.sortedBy { it.timeMs }
                    .orEmpty()
                lastLyricAt = null
            }
        }
    }

    private fun resetTrack() {
        shownArtwork = null
        lastSeekPosition = -1L
        lastLyricAt = null
        lyrics = emptyList()
        lyricsJob?.cancel()
        lyricsJob = null
        lyricsTrackKey = null
    }

    private fun widthFor(expanded: Boolean): Int {
        val screenWidth = context.resources.displayMetrics.widthPixels
        return if (expanded) {
            minOf(screenWidth - dp(24), dp(480)).coerceAtLeast(dp(200))
        } else {
            // Keep the collapsed pill as small as Spotify's so it stays out
            // of the way in games and other full-screen apps.
            minOf(dp(236), screenWidth - dp(24)).coerceAtLeast(dp(180))
        }
    }

    private fun pillBackground(expanded: Boolean): GradientDrawable = GradientDrawable().apply {
        shape = GradientDrawable.RECTANGLE
        setColor(PILL_COLOR)
        cornerRadius = dp(if (expanded) 22 else 18).toFloat()
        setStroke(dp(1), PILL_STROKE_COLOR)
    }

    private fun statusBarHeight(): Int {
        val id = context.resources.getIdentifier("status_bar_height", "dimen", "android")
        return if (id > 0) context.resources.getDimensionPixelSize(id) else dp(24)
    }

    private fun dp(value: Int): Int =
        (value * context.resources.displayMetrics.density).roundToInt()

    private fun formatTime(ms: Long): String {
        val seconds = ms.coerceAtLeast(0L) / 1000
        return String.format(java.util.Locale.ROOT, "%d:%02d", seconds / 60, seconds % 60)
    }

    private fun setTextIfChanged(view: TextView, text: CharSequence) {
        if (view.text != text) view.text = text
    }

    private class OverlayViews(root: View) {
        val header: View = root.findViewById(R.id.overlay_header)
        val artwork: ImageView = root.findViewById(R.id.overlay_artwork)
        val title: TextView = root.findViewById(R.id.overlay_title)
        val artist: TextView = root.findViewById(R.id.overlay_artist)
        val previous: ImageButton = root.findViewById(R.id.overlay_previous)
        val playPause: ImageButton = root.findViewById(R.id.overlay_play_pause)
        val next: ImageButton = root.findViewById(R.id.overlay_next)
        val expanded: ViewGroup = root.findViewById(R.id.overlay_expanded)
        val position: TextView = root.findViewById(R.id.overlay_position)
        val seek: SeekBar = root.findViewById(R.id.overlay_seek)
        val remaining: TextView = root.findViewById(R.id.overlay_remaining)
        val like: ImageButton = root.findViewById(R.id.overlay_like)
        val repeat: ImageButton = root.findViewById(R.id.overlay_repeat)
        val wave: WaveformView = root.findViewById(R.id.overlay_wave)
        val stop: ImageButton = root.findViewById(R.id.overlay_stop)
        val lyrics: TextView = root.findViewById(R.id.overlay_lyrics)
    }

    private companion object {
        const val PREFERENCES_NAME = "now_playing_overlay"
        const val KEY_PERMISSION_PROMPTED = "permission_prompted"
        const val PAUSE_GRACE_MS = 8_000L
        const val AUTO_COLLAPSE_MS = 7_000L
        const val TICK_MS = 1_000L
        const val EXPANDED_TICK_MS = 250L
        const val SEEK_UPDATE_MS = 250L
        const val PERMISSION_CHECK_MS = 2_000L
        const val LYRIC_WORDS = 6
        const val LYRIC_ANIMATION_MS = 220L
        const val EXPAND_ANIMATION_MS = 180L
        val WHITESPACE = Regex("\\s+")
        val PILL_COLOR = Color.parseColor("#F20A0A0C")
        val PILL_STROKE_COLOR = Color.parseColor("#26FFFFFF")
        val SEEK_TRACK_COLOR = Color.parseColor("#33FFFFFF")
    }
}
