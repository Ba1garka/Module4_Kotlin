package com.example.module6_2.domain.model

data class PrizeEntity(
    val id: String,
    val author: String,
    val imageUrl: String,
    val url: String,
    val awardYear: String = "",
    val category: String = ""
)