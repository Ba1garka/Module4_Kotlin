package com.example.module6_2.data.source

import com.example.module6_2.Network
import com.example.module6_2.data.model.LaureateResponse
import com.example.module6_2.data.model.PrizeResponse
import io.ktor.client.call.body
import io.ktor.client.request.get
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class PrizeDataSource {

    suspend fun getPrizes(): Result<List<PrizeResponse>> = withContext(Dispatchers.IO) {
        runCatching {
            Network.client.get("${Network.BASE_URL}prizes").body()
        }
    }

    suspend fun getPrizeById(prizeId: String): Result<PrizeResponse> = withContext(Dispatchers.IO) {
        runCatching {
            Network.client.get("${Network.BASE_URL}prizes/$prizeId").body()
        }
    }

    suspend fun getPrizeByYearAndCategory(year: String, category: String): Result<PrizeResponse> = withContext(Dispatchers.IO) {
        runCatching {
            Network.client.get("${Network.BASE_URL}prizes/$year/$category").body()
        }
    }

}
