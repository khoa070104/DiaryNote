package com.khoana.asmprm.asmprm.common

sealed class AppException(message: String? = null, cause: Throwable? = null) : Exception(message, cause) {
    class IoException(message: String? = null, cause: Throwable? = null) : AppException(message, cause)
    class DbException(message: String? = null, cause: Throwable? = null) : AppException(message, cause)
    class PermissionException(message: String? = null, cause: Throwable? = null) : AppException(message, cause)
    class ValidationException(message: String? = null, cause: Throwable? = null) : AppException(message, cause)
    class UnknownException(message: String? = null, cause: Throwable? = null) : AppException(message, cause)
}


