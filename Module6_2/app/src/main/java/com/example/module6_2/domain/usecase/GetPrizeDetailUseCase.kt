package com.example.module6_2.domain.usecase

import com.example.module6_2.domain.model.PrizeEntity
import com.example.module6_2.domain.repository.PrizeRepository


class GetPrizeDetailUseCase(
    private val prizeRepository: PrizeRepository
) {
    suspend operator fun invoke(prizeId: String): Result<PrizeEntity> {
        return prizeRepository.getPrizeById(prizeId)
    }
}