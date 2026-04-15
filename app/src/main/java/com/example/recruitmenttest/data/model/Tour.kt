package com.example.recruitmenttest.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Tour(
    val id: Long,
    val title: String,
    val shortDescription: String,
    val thumb: String,
    val startDate: String,
    val endDate: String,
    val price: Double
)
