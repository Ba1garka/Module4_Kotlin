package com.example.module6_2.data.repository

import com.example.module6_2.CategoryMapper
import com.example.module6_2.data.source.PrizeDataSource
import com.example.module6_2.domain.repository.PrizeRepository
import com.example.module6_2.domain.model.PrizeEntity

class PrizeRepositoryImpl(
    private val prizeDataSource: PrizeDataSource
) : PrizeRepository {

    override suspend fun getPrizes(): Result<List<PrizeEntity>> {
        val result = prizeDataSource.getPrizes()
        return result.map { responses ->
            responses.map { response ->
                PrizeEntity(
                    id = response.id,
                    author = response.fullName,
                    imageUrl = response.detailLink ?: "",
                    url = response.laureates.firstOrNull()?.portraitUrl ?: "",
                    awardYear = response.awardYear,  // ← добавить
                    category = response.category     // ← добавить
                )
            }
        }
    }

//    override suspend fun getPrizeById(prizeId: String): Result<PrizeEntity> {
//        val result = prizeDataSource.getPrizeById(prizeId)
//        return result.map { response ->
//            PrizeEntity(
//                id = response.id,
//                author = response.fullName,
//                imageUrl = response.detailLink ?: "",
//                thumbnailUrl = response.laureates.firstOrNull()?.portraitUrl ?: ""
//            )
//        }
//    }

    override suspend fun getPrizeById(prizeId: String): Result<PrizeEntity> {
        val parts = prizeId.split("_")
        if (parts.size == 2) {
            val year = parts[0]
            val categoryCode = parts[1]

            val dbCategory = CategoryMapper.toDbCategory(categoryCode)

            val result = prizeDataSource.getPrizeByYearAndCategory(year, dbCategory)
            return result.map { response ->
                PrizeEntity(
                    id = response.id,
                    author = response.fullName,
                    imageUrl = response.detailLink ?: "",
                    url = response.laureates.firstOrNull()?.portraitUrl ?: ""
                )
            }
        }
        return Result.failure(Exception("Неправильный формат id премии: $prizeId"))
    }
}