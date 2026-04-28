package com.example.data.repository

import com.example.domain.model.Prize
import com.example.domain.repository.FavoriteRepository
import com.example.domain.repository.PrizeRepository
import com.example.plugins.Prizes
import com.example.plugins.UserPrizes
import kotlinx.coroutines.Dispatchers
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.and
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.select
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction
import java.time.LocalDateTime

class FavoriteRepositoryImpl(
    private val prizeRepository: PrizeRepository
) : FavoriteRepository {

    override suspend fun getFavorites(userId: Int): List<Prize> = newSuspendedTransaction(Dispatchers.IO) {
        (UserPrizes innerJoin Prizes)
            .select { UserPrizes.userId eq userId }
            .map { row ->
                prizeRepository.getPrizeById(row[Prizes.id]) ?: error("Prize not found: ${row[Prizes.id]}")
            }
    }

    override suspend fun addFavorite(userId: Int, prizeId: String): Boolean = newSuspendedTransaction(Dispatchers.IO) {
        val exists = UserPrizes.select {
            (UserPrizes.userId eq userId) and (UserPrizes.prizeId eq prizeId)
        }.any()

        if (!exists) {
            UserPrizes.insert {
                it[this.userId] = userId
                it[this.prizeId] = prizeId
                it[addedAt] = LocalDateTime.now()
            }
            return@newSuspendedTransaction true
        }
        false
    }

    override suspend fun removeFavorite(userId: Int, prizeId: String): Boolean = newSuspendedTransaction(Dispatchers.IO) {
        val deleted = UserPrizes.deleteWhere {
            (UserPrizes.userId eq userId) and (UserPrizes.prizeId eq prizeId)
        }
        deleted > 0
    }
}