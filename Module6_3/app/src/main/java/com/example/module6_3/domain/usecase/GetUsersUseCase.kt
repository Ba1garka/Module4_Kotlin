package com.example.module6_3.domain.usecase

import com.example.module6_3.domain.model.UserEntity
import com.example.module6_3.domain.repository.UserRepository

class GetUsersUseCase(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(token: String): Result<List<UserEntity>> {
        return userRepository.getUsers(token)
    }
}