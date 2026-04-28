package com.example.data.repository



import com.example.domain.model.Laureate
import com.example.domain.model.Prize
import com.example.domain.repository.PrizeRepository
import com.example.domain.usecase.SyncPrizesUseCase
import com.example.plugins.Laureates
import com.example.plugins.Prizes
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.and
import org.jetbrains.exposed.sql.deleteAll
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.select
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.transaction

class PrizeRepositoryImpl : PrizeRepository {

    override suspend fun getAllPrizes(): List<Prize> = transaction {
        Prizes.selectAll().map { row ->
            Prize(
                id = row[Prizes.id],
                awardYear = row[Prizes.awardYear],
                category = row[Prizes.category],
                fullName = row[Prizes.fullName],
                motivation = row[Prizes.motivation],
                detailLink = row[Prizes.detailLink],
                laureates = getLaureatesForPrize(row[Prizes.id])
            )
        }
    }

    override suspend fun findPrizeByYearAndCategory(year: String, category: String): Prize? = transaction {
        Prizes.select {
            (Prizes.awardYear eq year) and (Prizes.category eq category)
        }.map { row ->
            Prize(
                id = row[Prizes.id],
                awardYear = row[Prizes.awardYear],
                category = row[Prizes.category],
                fullName = row[Prizes.fullName],
                motivation = row[Prizes.motivation],
                detailLink = row[Prizes.detailLink],
                laureates = getLaureatesForPrize(row[Prizes.id])
            )
        }.singleOrNull()
    }

    override suspend fun getPrizeById(prizeId: String): Prize? = transaction {
        Prizes.select { Prizes.id eq prizeId }
            .map { row ->
                Prize(
                    id = row[Prizes.id],
                    awardYear = row[Prizes.awardYear],
                    category = row[Prizes.category],
                    fullName = row[Prizes.fullName],
                    motivation = row[Prizes.motivation],
                    detailLink = row[Prizes.detailLink],
                    laureates = getLaureatesForPrize(row[Prizes.id])
                )
            }
            .singleOrNull()
    }



    override suspend fun savePrizes(prizes: List<Prize>) = transaction {
        prizes.forEach { prize ->
            Prizes.deleteWhere { Prizes.id eq prize.id }
            Prizes.insert {
                it[id] = prize.id
                it[awardYear] = prize.awardYear
                it[category] = prize.category
                it[fullName] = prize.fullName
                it[motivation] = prize.motivation
                it[detailLink] = prize.detailLink
            }

            prize.laureates.forEach { laureate ->

                Laureates.deleteWhere { Laureates.id eq laureate.id }

                Laureates.insert {
                    it[id] = laureate.id
                    it[prizeId] = prize.id
                    it[fullName] = laureate.fullName
                    it[portion] = laureate.portion
                    it[motivation] = laureate.motivation
                    it[portraitUrl] = laureate.portraitUrl
                }
            }
        }
    }

    private fun getLaureatesForPrize(prizeId: String): List<Laureate> = transaction {
        Laureates.select { Laureates.prizeId eq prizeId }
            .map { row ->
                Laureate(
                    id = row[Laureates.id],
                    fullName = row[Laureates.fullName],
                    portion = row[Laureates.portion],
                    motivation = row[Laureates.motivation],
                    portraitUrl = row[Laureates.portraitUrl]
                )
            }
    }

    override suspend fun getLaureatesByPrize(year: String, category: String): List<Laureate>? = withContext(Dispatchers.IO) {
        val prize = findPrizeByYearAndCategory(year, category)
        prize?.laureates
    }
}