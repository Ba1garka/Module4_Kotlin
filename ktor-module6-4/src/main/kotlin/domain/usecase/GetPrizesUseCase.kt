package com.example.domain.usecase

import com.example.domain.model.Prize
import com.example.domain.repository.PrizeRepository

class GetPrizesUseCase(
    private val prizeRepository: PrizeRepository
) {
    suspend operator fun invoke(): List<Prize> = prizeRepository.getAllPrizes()
}