package com.example.domain.model

import kotlinx.serialization.Serializable


@Serializable
data class Laureate(
    val id: String,
    val fullName: String,
    val portion: String?,
    val motivation: String,
    val portraitUrl: String?
)