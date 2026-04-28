package com.example.module6_2.domain.repository

interface AuthRepository {
    suspend fun login(username: String, password: String): Result<String>
}