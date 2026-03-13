package com.example.console

import kotlinx.coroutines.*
import kotlinx.serialization.json.Json
import java.io.IOException
import kotlin.system.measureTimeMillis
import kotlinx.coroutines.delay
import kotlin.random.Random


fun main() = runBlocking {

    val totalTime = measureTimeMillis {

        val usersDeferred : Deferred<List<String>> = async {
            try {
                loadUsers()
            } catch (e: Exception) {
                println("Users failed: ${e.message}")
                emptyList<String>()
            }
        }

        val salesDeferred : Deferred<Map<String, Int>> = async {
            try {
                loadSales()
            } catch (e: Exception) {
                println("Sales failed: ${e.message}")
                emptyMap<String, Int>()
            }
        }

        val weatherDeferred : Deferred<List<String>> = async {
            try {
                loadWeather()
            } catch (e: Exception) {
                println("Weather failed: ${e.message}")
                emptyList<String>()
            }
        }

        println("Results: ")

        val users = usersDeferred.await()
        val sales = salesDeferred.await()
        val weather = weatherDeferred.await()

        if (users.isNotEmpty()) {
            println("Users (${users.size}): $users")
        }

        if (sales.isNotEmpty()) {
            println("Sales: $sales")
        }

        if (weather.isNotEmpty()) {
            println("Weather:")
            weather.forEach { println("   $it") }
        }
    }

    println("-".repeat(50))
    println("Total time: ${totalTime / 1000.0} seconds")
}

// cимуляция загрузки пользователей (1800 мс)
suspend fun loadUsers(): List<String> {
    delay(1800)

    // 20% шанс ошибки для демонстрации обработки сбоев
    if (Random.nextInt(100) < 20) {
        throw IOException("User loading error")
    }

    val json = """
        [
            {"id":1, "name":"Alice"},
            {"id":2, "name":"Bob"},
            {"id":3, "name":"Ivan"},
            {"id":4, "name":"Olga"}
        ]
    """.trimIndent()

    val users = Json.decodeFromString<List<User>>(json)
    return users.map { it.name }
}

// cимуляция загрузки продаж (1200 мс)
suspend fun loadSales(): Map<String, Int> {
    delay(1200)

    if (Random.nextInt(100) < 20) {
        throw IOException("Sales loading error")
    }

    val json = """
        {
            "today": "2025-12-01",
            "items": [
                {"product": "Coffee", "qty": 42, "revenue": 1680},
                {"product": "Tea", "qty": 19, "revenue": 475}
            ]
        }
    """.trimIndent()

    val report = Json.decodeFromString<DaySales>(json)
    return report.items.map { it.product to it.qty }.toMap()
}

// cимуляция загрузки погоды (2500 мс)
suspend fun loadWeather(): List<String> {
    delay(2500)

    if (Random.nextInt(100) < 20) {
        throw IOException("Weather loading error")
    }

    val json = """
        [
            {"city": "Moscow", "temp": -18, "condition": "snow"},
            {"city": "New York", "temp": -5, "condition": "cloudy"},
            {"city": "Tokyo", "temp": 11, "condition": "rain"}
        ]
    """.trimIndent()

    val weatherList = Json.decodeFromString<List<Weather>>(json)
    return weatherList.map { "${it.city}: ${it.temp}C, ${it.condition}" }
}