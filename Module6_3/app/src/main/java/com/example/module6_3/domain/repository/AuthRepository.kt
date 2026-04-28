package com.example.module6_3.domain.repository

import com.example.module6_3.data.model.UserDto
import com.example.module6_3.domain.model.UserEntity

interface AuthRepository {
    suspend fun login(username: String, password: String): Result<UserEntity>
}