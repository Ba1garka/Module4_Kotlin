package com.example.domain.usecase

import com.example.domain.repository.FavoriteRepository

class RemoveFavoriteUseCase(private val favoriteRepository: FavoriteRepository) {
    suspend operator fun invoke(userId: Int, prizeId: String): Boolean =
        favoriteRepository.removeFavorite(userId, prizeId)
}