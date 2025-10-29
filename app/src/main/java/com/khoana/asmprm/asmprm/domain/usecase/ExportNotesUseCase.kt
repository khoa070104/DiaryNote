package com.khoana.asmprm.asmprm.domain.usecase

import com.khoana.asmprm.asmprm.domain.model.Note
import com.khoana.asmprm.asmprm.data.storage.FileHelper

class ExportNotesUseCase(
    private val fileHelper: FileHelper
) {
    suspend fun exportOne(note: Note): Boolean = fileHelper.exportNote(note)
    suspend fun exportAll(notes: List<Note>): Boolean = fileHelper.exportAllNotes(notes)
}


