package com.example.recruitmenttest.data.model

import kotlinx.serialization.Serializable

/**
 * Tour DTO
 */
@Serializable
data class Tour(
    val id: Long = 0L,
    val title: String = "",
    val shortDescription: String= "",
    val description: String = "",
    val thumb: String = "",
    val image: String = "",
    val startDate: String = "",
    val endDate: String = "",
    val price: Double = 0.0
)
