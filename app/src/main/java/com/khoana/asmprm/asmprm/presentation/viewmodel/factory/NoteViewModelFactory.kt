package com.khoana.asmprm.asmprm.presentation.viewmodel.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.khoana.asmprm.asmprm.di.ServiceLocator
import com.khoana.asmprm.asmprm.presentation.viewmodel.NoteViewModel

class NoteViewModelFactory(private val useCases: ServiceLocator.UseCases) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass == NoteViewModel::class.java) {
            @Suppress("UNCHECKED_CAST")
            return NoteViewModel(useCases) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}


