package com.example.module6_2.domain.usecase

import com.example.module6_2.domain.repository.FavoriteRepository


class AddFavoriteUseCase(
    private val favoriteRepository: FavoriteRepository
) {
    suspend operator fun invoke(prizeId: String): Result<Unit> {
        return favoriteRepository.addFavorite(prizeId)
    }
}