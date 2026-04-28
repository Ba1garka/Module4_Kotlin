package com.example.data.source

import com.example.presentation.dto.NobelPrizeApiDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
data class NobelApiResponse(
    @SerialName("nobelPrizes")
    val nobelPrizes: List<NobelPrizeApiDto>
)



class NobelApiDataSource {
    private val client = HttpClient(CIO) {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true;
                isLenient = true
            })
        }
    }

    suspend fun fetchPrizes(): List<NobelPrizeApiDto> {
        val response = client.get("https://api.nobelprize.org/2.1/nobelPrizes?limit=100")
        return response.body<NobelApiResponse>().nobelPrizes
    }
}