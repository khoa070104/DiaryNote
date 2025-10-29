package com.khoana.asmprm.asmprm.domain.usecase

import com.khoana.asmprm.asmprm.domain.model.Note
import com.khoana.asmprm.asmprm.domain.repository.NoteRepository
import kotlinx.coroutines.flow.Flow

class SearchNotesUseCase(
    private val repository: NoteRepository
) {
    operator fun invoke(query: String): Flow<List<Note>> = repository.searchNotes(query)
}


