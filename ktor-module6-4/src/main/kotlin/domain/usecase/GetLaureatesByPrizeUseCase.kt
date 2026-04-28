package com.example.domain.usecase

import com.example.domain.model.Laureate
import com.example.domain.repository.PrizeRepository

class GetLaureatesByPrizeUseCase(
    private val prizeRepository: PrizeRepository
) {
    suspend operator fun invoke(year: String, category: String): List<Laureate>? =
        prizeRepository.getLaureatesByPrize(year, category)
}