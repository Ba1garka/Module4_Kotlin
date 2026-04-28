package com.example.module6_2.data.model

import kotlinx.serialization.Serializable

@Serializable
data class PrizeResponse(
    val id: String,
    val awardYear: String,
    val category: String,
    val fullName: String,
    val motivation: String,
    val detailLink: String?,
    val laureates: List<LaureateResponse>
)