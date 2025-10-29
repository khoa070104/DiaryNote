package com.khoana.asmprm.asmprm.data.storage

import android.content.Context
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatDelegate
import com.khoana.asmprm.asmprm.common.Constants

class SharedPrefsHelper(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences(Constants.PREFERENCES_NAME, Context.MODE_PRIVATE)

    fun isDarkMode(): Boolean = prefs.getBoolean(KEY_DARK_MODE, false)
    fun fontSizeSp(): Int = prefs.getInt(KEY_FONT_SIZE, 16)

    fun applyDarkMode(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_DARK_MODE, enabled).apply()
        AppCompatDelegate.setDefaultNightMode(
            if (enabled) AppCompatDelegate.MODE_NIGHT_YES else AppCompatDelegate.MODE_NIGHT_NO
        )
    }

    fun applyFontSize(sizeSp: Int) {
        prefs.edit().putInt(KEY_FONT_SIZE, sizeSp).apply()
    }

    companion object {
        private const val KEY_DARK_MODE: String = "key_dark_mode"
        private const val KEY_FONT_SIZE: String = "key_font_size"
    }
}


