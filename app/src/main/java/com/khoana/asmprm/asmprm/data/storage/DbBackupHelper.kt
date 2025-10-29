package com.khoana.asmprm.asmprm.data.storage

import android.content.Context
import com.khoana.asmprm.asmprm.common.AppException
import com.khoana.asmprm.asmprm.common.Constants
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

class DbBackupHelper(private val appContext: Context) {

    private fun databaseFile(): File = appContext.getDatabasePath(Constants.DATABASE_NAME)

    suspend fun backup(): Boolean = withContext(Dispatchers.IO) {
        try {
            val source = databaseFile()
            val dir = File(appContext.filesDir, Constants.EXPORT_DIRECTORY)
            if (!dir.exists()) dir.mkdirs()
            val target = File(dir, "DiaryBackup.db")
            source.copyTo(target, overwrite = true)
            true
        } catch (t: Throwable) {
            throw AppException.IoException(cause = t)
        }
    }

    suspend fun restore(): Boolean = withContext(Dispatchers.IO) {
        try {
            val dir = File(appContext.filesDir, Constants.EXPORT_DIRECTORY)
            val backup = File(dir, "DiaryBackup.db")
            if (!backup.exists()) return@withContext false
            val target = databaseFile()
            backup.copyTo(target, overwrite = true)
            true
        } catch (t: Throwable) {
            throw AppException.IoException(cause = t)
        }
    }
}


