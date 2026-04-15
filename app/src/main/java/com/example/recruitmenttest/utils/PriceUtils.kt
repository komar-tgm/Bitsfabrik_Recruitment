package com.example.recruitmenttest.utils

import java.util.Locale

object PriceUtils {
    @JvmStatic
    fun formatPrice(price: Double): String {
        return String.format(Locale.getDefault(), "%.2f", price)
    }
}