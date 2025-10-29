package com.khoana.asmprm.asmprm.domain.usecase

import com.khoana.asmprm.asmprm.domain.model.Note
import com.khoana.asmprm.asmprm.domain.repository.NoteRepository
import kotlinx.coroutines.flow.Flow

class GetNotesUseCase(
    private val repository: NoteRepository
) {
    operator fun invoke(): Flow<List<Note>> = repository.getNotes()
}


