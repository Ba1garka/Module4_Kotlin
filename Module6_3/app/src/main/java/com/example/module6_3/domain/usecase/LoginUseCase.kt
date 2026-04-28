package com.example.module6_3.domain.usecase

import com.example.module6_3.data.source.TokenDataStore
import com.example.module6_3.domain.model.UserEntity
import com.example.module6_3.domain.repository.AuthRepository


class LoginUseCase(
    private val authRepository: AuthRepository,
    private val tokenDataStore: TokenDataStore
) {
    suspend operator fun invoke(username: String, password: String): Result<UserEntity> {
        val result = authRepository.login(username, password)
        result.onSuccess { user ->
            user.token?.let { tokenDataStore.saveToken(it) }
        }
        return result
    }
}