package com.example.module6_3.domain.usecase

import com.example.module6_3.domain.model.UserEntity
import com.example.module6_3.domain.repository.UserRepository


class GetUserDetailUseCase(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(token: String, userId: Int): Result<UserEntity> {
        return userRepository.getUserById(token, userId)
    }
}