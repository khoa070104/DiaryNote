package com.khoana.asmprm.asmprm.common

sealed class AppResult<out T> {
    data class Success<T>(val data: T) : AppResult<T>()
    data class Error(val error: AppException) : AppResult<Nothing>()
}


