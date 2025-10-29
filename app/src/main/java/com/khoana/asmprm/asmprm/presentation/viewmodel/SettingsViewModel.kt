package com.khoana.asmprm.asmprm.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khoana.asmprm.asmprm.data.storage.SharedPrefsHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SettingsViewModel(private val prefs: SharedPrefsHelper) : ViewModel() {
    private val _darkMode: MutableStateFlow<Boolean> = MutableStateFlow(prefs.isDarkMode())
    val darkMode: StateFlow<Boolean> = _darkMode

    private val _fontSizeSp: MutableStateFlow<Int> = MutableStateFlow(prefs.fontSizeSp())
    val fontSizeSp: StateFlow<Int> = _fontSizeSp

    fun setDarkMode(enabled: Boolean) {
        _darkMode.value = enabled
        viewModelScope.launch(Dispatchers.IO) { prefs.applyDarkMode(enabled) }
    }

    fun setFontSize(sizeSp: Int) {
        _fontSizeSp.value = sizeSp
        viewModelScope.launch(Dispatchers.IO) { prefs.applyFontSize(sizeSp) }
    }
}


