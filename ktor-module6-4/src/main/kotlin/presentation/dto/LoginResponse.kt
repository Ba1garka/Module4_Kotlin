package com.example.presentation.dto

import kotlinx.serialization.Serializable

@Serializable
data class LoginResponse(
    val token: String,
    val username: String,
    val expiresInMinutes: Int = 30
)