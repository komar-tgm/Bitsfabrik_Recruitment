package com.example.recruitmenttest.data.model

import kotlinx.serialization.Serializable

/**
 * Company Info DTO
 */
@Serializable
data class Company(
    val companyName: String,
    val street: String,
    val country: String,
    val phone: String
)
