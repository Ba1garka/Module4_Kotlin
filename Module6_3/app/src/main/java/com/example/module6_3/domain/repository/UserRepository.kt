package com.example.module6_3.domain.repository

import com.example.module6_3.domain.model.UserEntity

interface UserRepository {
    suspend fun getUsers(token: String): Result<List<UserEntity>>
    suspend fun  getUserById(token: String, userId: Int): Result<UserEntity>
}