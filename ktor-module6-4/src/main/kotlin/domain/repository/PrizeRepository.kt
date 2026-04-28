package com.example.domain.repository


import com.example.domain.model.Laureate
import com.example.domain.model.Prize

interface PrizeRepository {
    suspend fun getAllPrizes(): List<Prize>
    suspend fun findPrizeByYearAndCategory(year: String, category: String): Prize?
    suspend fun getPrizeById(prizeId: String): Prize?
    suspend fun savePrizes(prizes: List<Prize>)
    suspend fun getLaureatesByPrize(year: String, category: String): List<Laureate>?
}
