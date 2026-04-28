package com.example.presentation.dto


import com.example.domain.model.Prize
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
) {
    companion object {
        fun fromDomain(prize: Prize): PrizeResponse = PrizeResponse(
            id = prize.id,
            awardYear = prize.awardYear,
            category = prize.category,
            fullName = prize.fullName,
            motivation = prize.motivation,
            detailLink = prize.detailLink,
            laureates = prize.laureates.map { LaureateResponse.fromDomain(it) }
        )
    }
}