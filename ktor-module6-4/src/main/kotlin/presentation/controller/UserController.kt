package com.example.presentation.controller

import com.example.domain.usecase.*
import com.example.presentation.dto.UserResponse

class UserController(
    private val getUserProfileUseCase: GetUserProfileUseCase,
    private val getFavoritesUseCase: GetFavoritesUseCase,
    private val addFavoriteUseCase: AddFavoriteUseCase,
    private val removeFavoriteUseCase: RemoveFavoriteUseCase
) {
    suspend fun getProfile(userId: Int): UserResponse? {
        val user = getUserProfileUseCase(userId)
        return user?.let { UserResponse(it.id, it.username, it.role) }
    }

    suspend fun getFavorites(userId: Int) = getFavoritesUseCase(userId)
    suspend fun addFavorite(userId: Int, prizeId: String) = addFavoriteUseCase(userId, prizeId)
    suspend fun removeFavorite(userId: Int, prizeId: String) = removeFavoriteUseCase(userId, prizeId)
}