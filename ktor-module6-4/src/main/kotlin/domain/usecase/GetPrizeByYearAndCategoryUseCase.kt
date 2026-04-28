package com.example.domain.usecase


import com.example.domain.model.Prize
import com.example.domain.repository.PrizeRepository

class GetPrizeByYearAndCategoryUseCase(
    private val prizeRepository: PrizeRepository
) {
    suspend operator fun invoke(year: String, category: String): Prize? =
        prizeRepository.findPrizeByYearAndCategory(year, category)
}