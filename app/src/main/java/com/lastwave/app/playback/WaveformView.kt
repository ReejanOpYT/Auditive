package com.lastwave.app.playback

import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import android.view.animation.LinearInterpolator
import kotlin.math.sin

/**
 * Small five-bar equalizer used by the floating now-playing overlay.
 *
 * Bars breathe with a sine wave while playback is active and freeze flat
 * when paused. Draws itself, so no drawable or extra dependency is needed.
 */
class WaveformView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
) : View(context, attrs) {

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = BAR_COLOR
        strokeCap = Paint.Cap.ROUND
    }
    private var phase = 0f
    private var playing = false

    private val animator = ValueAnimator.ofFloat(0f, (2 * Math.PI).toFloat()).apply {
        duration = 900L
        repeatCount = ValueAnimator.INFINITE
        interpolator = LinearInterpolator()
        addUpdateListener {
            phase = it.animatedValue as Float
            invalidate()
        }
    }

    /** Starts or stops the breathing animation. Safe to call every tick. */
    fun setPlaying(value: Boolean) {
        if (playing == value) return
        playing = value
        if (value) animator.start() else {
            animator.cancel()
            phase = 0f
            invalidate()
        }
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val count = HEIGHTS.size
        if (width <= 0 || height <= 0) return
        val barWidth = width / (count * 1.8f)
        paint.strokeWidth = barWidth
        val step = width.toFloat() / count
        val centerY = height / 2f
        for (i in 0 until count) {
            val wave = if (playing) {
                0.55f + 0.45f * sin(phase + i * 0.9f)
            } else {
                HEIGHTS[i]
            }
            val barHeight = (height * HEIGHTS[i] * wave).coerceIn(barWidth, height.toFloat())
            val x = step * i + step / 2f
            canvas.drawLine(x, centerY - barHeight / 2f, x, centerY + barHeight / 2f, paint)
        }
    }

    override fun onDetachedFromWindow() {
        animator.cancel()
        super.onDetachedFromWindow()
    }

    private companion object {
        val HEIGHTS = floatArrayOf(0.45f, 0.75f, 1f, 0.6f, 0.85f)
        val BAR_COLOR = android.graphics.Color.parseColor("#B48CFF")
    }
}
