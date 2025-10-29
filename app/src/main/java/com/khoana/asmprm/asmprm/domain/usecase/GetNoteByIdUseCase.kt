package com.khoana.asmprm.asmprm.domain.usecase

import com.khoana.asmprm.asmprm.domain.model.Note
import com.khoana.asmprm.asmprm.domain.repository.NoteRepository

class GetNoteByIdUseCase(
    private val repository: NoteRepository
) {
    suspend operator fun invoke(id: Int): Note? = repository.getNoteById(id)
}


