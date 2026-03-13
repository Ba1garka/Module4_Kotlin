package com.example.module43.module439


data class City(
    val name: String,
    val id: Int
)

object Cities {
    val list = listOf(
        City("Москва", 1),
        City("Лондон", 2),
        City("Нью-Йорк", 3),
        City("Токио", 4)
    )
}