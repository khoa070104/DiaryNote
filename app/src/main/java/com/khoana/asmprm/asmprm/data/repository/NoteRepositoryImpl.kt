package com.khoana.asmprm.asmprm.data.repository

import com.khoana.asmprm.asmprm.data.db.NoteDao
import com.khoana.asmprm.asmprm.data.mapper.toDomain
import com.khoana.asmprm.asmprm.data.mapper.toEntity
import com.khoana.asmprm.asmprm.domain.model.Note
import com.khoana.asmprm.asmprm.domain.repository.NoteRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class NoteRepositoryImpl(
    private val noteDao: NoteDao
) : NoteRepository {

    override fun getNotes(): Flow<List<Note>> =
        noteDao.getAll().map { list -> list.map { it.toDomain() } }

    override fun searchNotes(query: String): Flow<List<Note>> =
        noteDao.search(query).map { list -> list.map { it.toDomain() } }

    override suspend fun getNoteById(id: Int): Note? = withContext(Dispatchers.IO) {
        noteDao.getById(id)?.toDomain()
    }

    override suspend fun insert(note: Note) = withContext(Dispatchers.IO) {
        noteDao.insert(note.toEntity())
    }

    override suspend fun update(note: Note) = withContext(Dispatchers.IO) {
        noteDao.update(note.toEntity())
    }

    override suspend fun delete(note: Note) = withContext(Dispatchers.IO) {
        noteDao.delete(note.toEntity())
    }
}


