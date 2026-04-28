package com.example.domain.repository

import com.example.domain.model.User

interface UserRepository {
    suspend fun findByUsername(username: String): User?
    suspend fun validateCredentials(username: String, password: String): User?
    suspend fun createUser(username: String, passwordHash: String): User
    suspend fun getUserProfile(userId: Int): User?
}



