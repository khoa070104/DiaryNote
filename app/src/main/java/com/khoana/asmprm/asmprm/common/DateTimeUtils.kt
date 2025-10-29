package com.khoana.asmprm.asmprm.common

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object DateTimeUtils {
    fun nowFormatted(): String = SimpleDateFormat(Constants.DATE_FORMAT, Locale.getDefault()).format(Date())
}


