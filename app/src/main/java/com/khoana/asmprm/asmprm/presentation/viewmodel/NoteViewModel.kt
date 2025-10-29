package com.khoana.asmprm.asmprm.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khoana.asmprm.asmprm.di.ServiceLocator
import com.khoana.asmprm.asmprm.domain.model.Note
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class NoteViewModel(private val useCases: ServiceLocator.UseCases) : ViewModel() {

    private val queryState: MutableStateFlow<String> = MutableStateFlow("")

    val notes: StateFlow<List<Note>> = queryState
        .flatMapLatest { q -> if (q.isBlank()) useCases.getAll() else useCases.search(q) }
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun setQuery(query: String) {
        viewModelScope.launch(Dispatchers.Main) {
            queryState.value = query
        }
    }

    fun add(note: Note) {
        viewModelScope.launch(Dispatchers.IO) {
            useCases.add(note)
        }
    }

    fun update(note: Note) {
        viewModelScope.launch(Dispatchers.IO) {
            useCases.update(note)
        }
    }

    fun delete(note: Note) {
        viewModelScope.launch(Dispatchers.IO) {
            useCases.delete(note)
        }
    }
}


