package com.example.presentation.dto

import com.example.domain.model.Laureate
import kotlinx.serialization.Serializable

@Serializable
data class LaureateResponse(
    val id: String,
    val fullName: String,
    val portion: String?,
    val motivation: String,
    val portraitUrl: String?
) {
    companion object {
        fun fromDomain(laureate: Laureate): LaureateResponse = LaureateResponse(
            id = laureate.id,
            fullName = laureate.fullName,
            portion = laureate.portion,
            motivation = laureate.motivation,
            portraitUrl = laureate.portraitUrl
        )
    }
}