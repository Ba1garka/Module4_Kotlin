package com.example.domain.usecase

import com.example.domain.repository.UserRepository
import com.example.security.JwtConfig

class LoginUseCase(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(username: String, password: String): String? {
        val user = userRepository.validateCredentials(username, password)
        return if (user != null) {
            JwtConfig.generateToken(user.id, user.username, user.role)
        } else null
    }
}