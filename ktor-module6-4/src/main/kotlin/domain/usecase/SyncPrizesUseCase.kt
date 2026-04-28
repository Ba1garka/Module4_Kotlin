package com.example.domain.usecase



import com.example.data.source.NobelApiDataSource
import com.example.domain.model.Laureate
import com.example.domain.model.Prize
import com.example.domain.repository.PrizeRepository

class SyncPrizesUseCase(private val prizeRepository: PrizeRepository) {
    private val apiDataSource = NobelApiDataSource()

    suspend operator fun invoke() {
        val apiPrizes = apiDataSource.fetchPrizes()
        val prizes = apiPrizes.map { apiPrize ->
            Prize(
                id = "${apiPrize.awardYear}_${apiPrize.category.en}",
                awardYear = apiPrize.awardYear,
                category = apiPrize.category.en,
                fullName = apiPrize.categoryFullName?.get("en") ?: apiPrize.category.en,
                motivation = "Nobel Prize in ${apiPrize.category.en} at ${apiPrize.awardYear}",
                detailLink = "https://www.nobelprize.org/prizes/${apiPrize.category.en.lowercase()}/${apiPrize.awardYear}/",
                laureates = apiPrize.laureates?.mapNotNull { laureate ->

                    val fullName = laureate.fullName?.get("en") ?: laureate.orgName?.get("en")

                    if (fullName != null) {
                        Laureate(
                            id = laureate.id,
                            fullName = fullName,
                            portion = laureate.portion,
                            motivation = laureate.motivation?.get("en") ?: "",
                            portraitUrl = laureate.portraitUrl
                        )
                    } else null
                } ?: emptyList()
            )
        }
        prizeRepository.savePrizes(prizes)
    }
}