package com.example.module6_2.data.model

import kotlinx.serialization.Serializable

@Serializable
data class LoginResponse(
    val token: String,
    val username: String,
    val expiresInMinutes: Int = 30
)