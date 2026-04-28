package com.example.module6_3.domain.model



data class UserEntity(
    val id: Int,
    val username: String,
    val email: String,
    val firstName: String,
    val lastName: String,
    val gender: String?,
    val image: String,
    val token: String?
)