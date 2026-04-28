package com.example.domain.model

import kotlinx.serialization.Serializable


@Serializable
data class Prize(
    val id: String,
    val awardYear: String,
    val category: String,
    val fullName: String,
    val motivation: String,
    val detailLink: String? = null,
    val laureates: List<Laureate> = emptyList()
)