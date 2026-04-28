package com.example.presentation.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class CategoryApiDto(
    @SerialName("en")
    val en: String
)


@Serializable
data class NobelPrizeApiDto(
    @SerialName("id")
    val id: String? = null,
    @SerialName("awardYear")
    val awardYear: String,
    @SerialName("category")
    val category: CategoryApiDto,
    @SerialName("categoryFullName")
    val categoryFullName: Map<String, String>?,
    @SerialName("laureates")
    val laureates: List<LaureateApiDto>? = null
)
