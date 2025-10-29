package com.khoana.asmprm.asmprm.domain.usecase

import com.khoana.asmprm.asmprm.domain.model.Note
import com.khoana.asmprm.asmprm.domain.repository.NoteRepository

class DeleteNoteUseCase(
    private val repository: NoteRepository
) {
    suspend operator fun invoke(note: Note) {
        repository.delete(note)
    }
}


