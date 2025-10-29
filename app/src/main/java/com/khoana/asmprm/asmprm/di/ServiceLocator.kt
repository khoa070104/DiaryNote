package com.khoana.asmprm.asmprm.di

import android.content.Context
import androidx.room.Room
import com.khoana.asmprm.asmprm.common.Constants
import com.khoana.asmprm.asmprm.data.db.NoteDao
import com.khoana.asmprm.asmprm.data.db.NoteDatabase
import com.khoana.asmprm.asmprm.data.repository.NoteRepositoryImpl
import com.khoana.asmprm.asmprm.data.storage.DbBackupHelper
import com.khoana.asmprm.asmprm.data.storage.FileHelper
import com.khoana.asmprm.asmprm.data.storage.SharedPrefsHelper
import com.khoana.asmprm.asmprm.domain.repository.NoteRepository
import com.khoana.asmprm.asmprm.domain.usecase.AddNoteUseCase
import com.khoana.asmprm.asmprm.domain.usecase.BackupDbUseCase
import com.khoana.asmprm.asmprm.domain.usecase.DeleteNoteUseCase
import com.khoana.asmprm.asmprm.domain.usecase.ExportNotesUseCase
import com.khoana.asmprm.asmprm.domain.usecase.GetNotesUseCase
import com.khoana.asmprm.asmprm.domain.usecase.GetNoteByIdUseCase
import com.khoana.asmprm.asmprm.domain.usecase.RestoreDbUseCase
import com.khoana.asmprm.asmprm.domain.usecase.SearchNotesUseCase
import com.khoana.asmprm.asmprm.domain.usecase.UpdateNoteUseCase

object ServiceLocator {

    @Volatile
    private var database: NoteDatabase? = null

    fun provideDatabase(context: Context): NoteDatabase =
        database ?: synchronized(this) {
            database ?: Room.databaseBuilder(
                context.applicationContext,
                NoteDatabase::class.java,
                Constants.DATABASE_NAME
            ).build().also { database = it }
        }

    fun provideNoteDao(context: Context): NoteDao = provideDatabase(context).noteDao()

    fun provideRepository(context: Context): NoteRepository =
        NoteRepositoryImpl(provideNoteDao(context))

    fun provideFileHelper(context: Context): FileHelper = FileHelper(context.applicationContext)

    fun provideDbBackupHelper(context: Context): DbBackupHelper = DbBackupHelper(context.applicationContext)

    fun provideSharedPrefsHelper(context: Context): SharedPrefsHelper = SharedPrefsHelper(context.applicationContext)

    fun provideUseCases(context: Context): UseCases = UseCases(
        add = AddNoteUseCase(provideRepository(context)),
        getAll = GetNotesUseCase(provideRepository(context)),
        getById = GetNoteByIdUseCase(provideRepository(context)),
        delete = DeleteNoteUseCase(provideRepository(context)),
        update = UpdateNoteUseCase(provideRepository(context)),
        export = ExportNotesUseCase(provideFileHelper(context)),
        backup = BackupDbUseCase(provideDbBackupHelper(context)),
        restore = RestoreDbUseCase(provideDbBackupHelper(context)),
        search = SearchNotesUseCase(provideRepository(context))
    )

    data class UseCases(
        val add: AddNoteUseCase,
        val getAll: GetNotesUseCase,
        val getById: GetNoteByIdUseCase,
        val delete: DeleteNoteUseCase,
        val update: UpdateNoteUseCase,
        val export: ExportNotesUseCase,
        val backup: BackupDbUseCase,
        val restore: RestoreDbUseCase,
        val search: SearchNotesUseCase
    )
}


