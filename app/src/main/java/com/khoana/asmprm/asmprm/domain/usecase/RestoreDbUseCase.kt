package com.khoana.asmprm.asmprm.domain.usecase

import com.khoana.asmprm.asmprm.data.storage.DbBackupHelper

class RestoreDbUseCase(
    private val dbBackupHelper: DbBackupHelper
) {
    suspend operator fun invoke(): Boolean = dbBackupHelper.restore()
}


