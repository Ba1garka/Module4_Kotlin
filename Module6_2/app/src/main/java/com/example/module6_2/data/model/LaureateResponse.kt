package com.example.module6_2.data.model

import kotlinx.serialization.Serializable

@Serializable
data class LaureateResponse(
    val id: String,
    val fullName: String,
    val portion: String?,
    val motivation: String,
    val portraitUrl: String?
)