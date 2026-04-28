package com.example.module6_2.data.source

import com.example.module6_2.Network
import com.example.module6_2.data.model.PrizeResponse
import com.example.module6_2.data.model.UserResponse
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.post
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class UserDataSource {

    suspend fun getUserProfile(): Result<UserResponse> = withContext(Dispatchers.IO) {
        runCatching {
            Network.client.get("${Network.BASE_URL}users/me").body()
        }
    }

    suspend fun getFavoritePrizes(): Result<List<PrizeResponse>> = withContext(Dispatchers.IO) {
        runCatching {
            Network.client.get("${Network.BASE_URL}users/me/prizes").body()
        }
    }

    suspend fun addFavorite(prizeId: String): Result<Unit> = withContext(Dispatchers.IO) {
        runCatching {
            Network.client.post("${Network.BASE_URL}users/me/prizes/$prizeId")
            Unit
        }
    }

    suspend fun removeFavorite(prizeId: String): Result<Unit> = withContext(Dispatchers.IO) {
        runCatching {
            Network.client.delete("${Network.BASE_URL}users/me/prizes/$prizeId")
            Unit
        }
    }

    suspend fun isFavorite(prizeId: String): Result<Boolean> = withContext(Dispatchers.IO) {
        runCatching {
            val favorites = Network.client.get("${Network.BASE_URL}users/me/prizes").body<List<PrizeResponse>>()
            favorites.any { it.id == prizeId }
        }
    }
}