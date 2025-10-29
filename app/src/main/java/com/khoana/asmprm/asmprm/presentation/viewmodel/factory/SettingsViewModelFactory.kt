package com.khoana.asmprm.asmprm.presentation.viewmodel.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.khoana.asmprm.asmprm.data.storage.SharedPrefsHelper
import com.khoana.asmprm.asmprm.presentation.viewmodel.SettingsViewModel

class SettingsViewModelFactory(private val prefsHelper: SharedPrefsHelper) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass == SettingsViewModel::class.java) {
            @Suppress("UNCHECKED_CAST")
            return SettingsViewModel(prefsHelper) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}


