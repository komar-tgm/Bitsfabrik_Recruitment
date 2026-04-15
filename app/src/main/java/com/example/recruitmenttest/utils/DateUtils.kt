package com.example.recruitmenttest.utils

import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter

object DateUtils {
    @JvmStatic
    fun formatDate(dateAsString: String): String {
        val parsed = OffsetDateTime.parse(dateAsString)

        val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm")
        return parsed.format(formatter)
    }
}