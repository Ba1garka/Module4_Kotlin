package com.example.module6_2.domain.usecase

import com.example.module6_2.domain.model.User
import com.example.module6_2.domain.repository.FavoriteRepository


class GetUserProfileUseCase(
    private val favoriteRepository: FavoriteRepository
) {
    suspend operator fun invoke(): Result<User> {
        return favoriteRepository.getUserProfile()
    }
}