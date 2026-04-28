package com.example.module6_3.data.repository

import com.example.module6_3.data.source.AuthDataSource
import com.example.module6_3.domain.model.UserEntity
import com.example.module6_3.domain.repository.AuthRepository

class AuthRepositoryImpl(
    private val authDataSource: AuthDataSource
) : AuthRepository {

    override suspend fun login(username: String, password: String): Result<UserEntity> {
        return authDataSource.login(username, password).map { response ->
            UserEntity(
                id = response.id,
                username = response.username,
                email = response.email,
                firstName = response.firstName,
                lastName = response.lastName,
                gender = response.gender,
                image = response.image,
                token = response.token
            )

        }

    }
}