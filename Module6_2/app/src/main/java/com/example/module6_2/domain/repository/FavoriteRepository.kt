package com.example.module6_2.domain.repository

import com.example.module6_2.domain.model.PrizeEntity
import com.example.module6_2.domain.model.User

interface FavoriteRepository {
    suspend fun getFavorites(): Result<List<PrizeEntity>>
    suspend fun addFavorite(prizeId: String): Result<Unit>
    suspend fun removeFavorite(prizeId: String): Result<Unit>

    suspend fun getUserProfile(): Result<User>
}