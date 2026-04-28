package com.example.module6_2.domain.repository

import com.example.module6_2.domain.model.PrizeEntity

interface PrizeRepository {
    suspend fun getPrizes(): Result<List<PrizeEntity>>
    suspend fun getPrizeById(prizeId: String): Result<PrizeEntity>
}