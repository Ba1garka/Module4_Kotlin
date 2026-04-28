package com.example.module6_2.data.repository

import com.example.module6_2.TokenManager
import com.example.module6_2.data.source.AuthDataSource
import com.example.module6_2.domain.repository.AuthRepository

class AuthRepositoryImpl(
    private val authDataSource: AuthDataSource
) : AuthRepository {

    override suspend fun login(username: String, password: String): Result<String> {
        val result = authDataSource.login(username, password)
        return result.map { response ->
            TokenManager.saveToken(response.token)
            response.token
        }
    }
}