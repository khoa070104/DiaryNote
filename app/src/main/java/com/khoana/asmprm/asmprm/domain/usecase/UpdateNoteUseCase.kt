package com.khoana.asmprm.asmprm.domain.usecase

import com.khoana.asmprm.asmprm.common.AppException
import com.khoana.asmprm.asmprm.common.Messages
import com.khoana.asmprm.asmprm.domain.model.Note
import com.khoana.asmprm.asmprm.domain.repository.NoteRepository

class UpdateNoteUseCase(
    private val repository: NoteRepository
) {
    suspend operator fun invoke(note: Note) {
        if (note.title.isBlank()) throw AppException.ValidationException(Messages.VALIDATION_TITLE_REQUIRED)
        repository.update(note)
    }
}


