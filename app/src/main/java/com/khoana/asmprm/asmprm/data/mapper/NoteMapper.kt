package com.khoana.asmprm.asmprm.data.mapper

import com.khoana.asmprm.asmprm.data.db.NoteEntity
import com.khoana.asmprm.asmprm.domain.model.Note

fun NoteEntity.toDomain(): Note = Note(
    id = id,
    title = title,
    content = content,
    date = date
)

fun Note.toEntity(): NoteEntity = NoteEntity(
    id = id,
    title = title,
    content = content,
    date = date
)


