package com.example.presentation.controller

import com.example.domain.usecase.GetLaureatesByPrizeUseCase
import com.example.domain.usecase.GetPrizeByYearAndCategoryUseCase
import com.example.domain.usecase.GetPrizesUseCase
import com.example.presentation.dto.LaureateResponse
import com.example.presentation.dto.PrizeResponse

class PrizeController(
    private val getPrizesUseCase: GetPrizesUseCase,
    private val getPrizeByYearAndCategoryUseCase: GetPrizeByYearAndCategoryUseCase,
    private val getLaureatesByPrizeUseCase: GetLaureatesByPrizeUseCase
) {

    suspend fun getAllPrizes(): List<PrizeResponse> =
        getPrizesUseCase().map { PrizeResponse.fromDomain(it) }

    suspend fun getPrizeByYearAndCategory(year: String, category: String): PrizeResponse? =
        getPrizeByYearAndCategoryUseCase(year, category)?.let { PrizeResponse.fromDomain(it) }

    suspend fun getLaureatesByPrize(year: String, category: String): List<LaureateResponse>? =
        getLaureatesByPrizeUseCase(year, category)?.map { LaureateResponse.fromDomain(it) }
}