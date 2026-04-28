package com.example.module6_2.data.repository

import com.example.module6_2.data.source.UserDataSource
import com.example.module6_2.domain.repository.FavoriteRepository
import com.example.module6_2.domain.model.PrizeEntity
import com.example.module6_2.domain.model.User

class FavoriteRepositoryImpl(
    private val userDataSource: UserDataSource
) : FavoriteRepository {

    override suspend fun getFavorites(): Result<List<PrizeEntity>> {
        val result = userDataSource.getFavoritePrizes()
        return result.map { responses ->
            responses.map { response ->
                PrizeEntity(
                    id = response.id,
                    author = response.fullName,
                    imageUrl = response.detailLink ?: "",
                    url = response.laureates.firstOrNull()?.portraitUrl ?: ""
                )
            }
        }
    }

    override suspend fun addFavorite(prizeId: String): Result<Unit> {
        return userDataSource.addFavorite(prizeId)
    }

    override suspend fun removeFavorite(prizeId: String): Result<Unit> {
        return userDataSource.removeFavorite(prizeId)
    }

    override suspend fun getUserProfile(): Result<User> {
        val result = userDataSource.getUserProfile()
        return result.map { response ->
            User(
                id = response.id,
                username = response.username,
                role = response.role
            )
        }
    }
}