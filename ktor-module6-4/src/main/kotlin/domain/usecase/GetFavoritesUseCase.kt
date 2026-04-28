package com.example.domain.usecase

import com.example.domain.model.Prize
import com.example.domain.repository.FavoriteRepository

class GetFavoritesUseCase(private val favoriteRepository: FavoriteRepository) {
    suspend operator fun invoke(userId: Int): List<Prize> = favoriteRepository.getFavorites(userId)
}