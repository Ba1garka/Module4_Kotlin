package com.example.module6_2.domain.usecase

import com.example.module6_2.domain.model.PrizeEntity
import com.example.module6_2.domain.repository.PrizeRepository

class GetPrizesUseCase(
    private val prizeRepository: PrizeRepository
) {
    suspend operator fun invoke(): Result<List<PrizeEntity>> {
        return prizeRepository.getPrizes()
    }
}