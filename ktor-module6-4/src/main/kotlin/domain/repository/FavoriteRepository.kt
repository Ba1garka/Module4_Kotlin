package com.example.domain.repository

import com.example.domain.model.Prize

interface FavoriteRepository {
    suspend fun getFavorites(userId: Int): List<Prize>
    suspend fun addFavorite(userId: Int, prizeId: String): Boolean
    suspend fun removeFavorite(userId: Int, prizeId: String): Boolean
}