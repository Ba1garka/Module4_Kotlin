package com.example.module6_2.domain.usecase

import com.example.module6_2.domain.repository.FavoriteRepository


class RemoveFavoriteUseCase(
    private val favoriteRepository: FavoriteRepository
) {
    suspend operator fun invoke(prizeId: String): Result<Unit> {
        return favoriteRepository.removeFavorite(prizeId)
    }
}