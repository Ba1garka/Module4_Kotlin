package com.example.domain.usecase

import com.example.domain.model.User
import com.example.domain.repository.UserRepository
import com.example.presentation.dto.UserResponse

class GetUserProfileUseCase(private val userRepository: UserRepository) {
    suspend operator fun invoke(userId: Int): User? = userRepository.getUserProfile(userId)
}