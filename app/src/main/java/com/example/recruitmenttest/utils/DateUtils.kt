package com.example.recruitmenttest.utils

import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException

/**
 * Utils class for parsing date
 */
object DateUtils {
    @JvmStatic
    fun formatDate(dateAsString: String): String {
        try {
            val parsed = OffsetDateTime.parse(dateAsString)

            val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm")
            return parsed.format(formatter)
        } catch (_: DateTimeParseException) {
            return ""
        }
    }
}