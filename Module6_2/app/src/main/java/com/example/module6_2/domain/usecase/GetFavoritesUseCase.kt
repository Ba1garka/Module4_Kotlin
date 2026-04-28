package com.example.module6_2.domain.usecase

import com.example.module6_2.domain.model.PrizeEntity
import com.example.module6_2.domain.repository.FavoriteRepository

class GetFavoritesUseCase(
    private val favoriteRepository: FavoriteRepository
) {
    suspend operator fun invoke(): Result<List<PrizeEntity>> {
        return favoriteRepository.getFavorites()
    }
}
