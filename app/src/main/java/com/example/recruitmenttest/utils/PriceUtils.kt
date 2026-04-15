package com.example.recruitmenttest.utils

import java.util.Locale

/**
 * Utils class for formatting price
 */
object PriceUtils {
    @JvmStatic
    fun formatPrice(price: Double): String {
        return String.format(Locale.getDefault(), "%.2f", price)
    }
}