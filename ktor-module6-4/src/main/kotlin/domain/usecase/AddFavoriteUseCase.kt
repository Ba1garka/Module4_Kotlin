package com.example.domain.usecase

import com.example.domain.repository.FavoriteRepository

class AddFavoriteUseCase(private val favoriteRepository: FavoriteRepository) {
    suspend operator fun invoke(userId: Int, prizeId: String): Boolean =
        favoriteRepository.addFavorite(userId, prizeId)
}