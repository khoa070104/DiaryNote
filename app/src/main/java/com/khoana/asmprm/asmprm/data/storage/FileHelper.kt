package com.khoana.asmprm.asmprm.data.storage

import android.content.ContentValues
import android.content.Context
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import com.khoana.asmprm.asmprm.common.AppException
import com.khoana.asmprm.asmprm.common.Constants
import com.khoana.asmprm.asmprm.domain.model.Note
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

class FileHelper(private val appContext: Context) {

    suspend fun exportNote(note: Note): Boolean = withContext(Dispatchers.IO) {
        try {
            writeToDownloads("note_${note.id}${Constants.EXPORT_FILE_EXTENSION}", formatNote(note))
        } catch (t: Throwable) {
            throw AppException.IoException(cause = t)
        }
    }

    suspend fun exportAllNotes(notes: List<Note>): Boolean = withContext(Dispatchers.IO) {
        try {
            val content = notes.joinToString(separator = "\n\n") { formatNote(it) }
            writeToDownloads("notes_all${Constants.EXPORT_FILE_EXTENSION}", content)
        } catch (t: Throwable) {
            throw AppException.IoException(cause = t)
        }
    }

    private fun formatNote(note: Note): String = buildString {
        appendLine(note.title)
        appendLine(note.date)
        appendLine()
        append(note.content)
    }

    private fun writeToDownloads(fileName: String, content: String): Boolean {
        val resolver = appContext.contentResolver
        val values = ContentValues().apply {
            put(MediaStore.Downloads.DISPLAY_NAME, fileName)
            put(MediaStore.Downloads.MIME_TYPE, "text/plain")
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                put(MediaStore.Downloads.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS + "/" + Constants.EXPORT_DIRECTORY)
            }
        }
        val uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values) ?: return false
        resolver.openOutputStream(uri)?.use { out ->
            out.write(content.toByteArray())
            out.flush()
        } ?: return false
        return true
    }
}


