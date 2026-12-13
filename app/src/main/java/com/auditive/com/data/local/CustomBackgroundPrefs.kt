package com.auditive.com.data.local

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/**
 * App-wide custom background photo.
 *
 * Stored in plain SharedPreferences (the value is only a content URI) and
 * mirrored into a [MutableStateFlow] so the theme recomposes immediately after
 * the user picks a new image.
 */
object CustomBackgroundPrefs {
    private const val FILE = "auditive_custom_bg"
    private const val KEY = "uri"

    private val _uri = MutableStateFlow<String?>(null)
    val uri: StateFlow<String?> = _uri

    @Volatile
    private var loaded = false

    fun ensureLoaded(context: Context) {
        if (loaded) return
        loaded = true
        _uri.value = prefs(context).getString(KEY, null)
    }

    fun set(context: Context, value: String?) {
        loaded = true
        prefs(context).edit().apply {
            if (value == null) remove(KEY) else putString(KEY, value)
        }.apply()
        _uri.value = value
    }

    private fun prefs(context: Context) =
        context.applicationContext.getSharedPreferences(FILE, Context.MODE_PRIVATE)
}
