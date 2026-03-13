package com.example.console

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class User(
    @SerialName("id")
    val id: Int,
    @SerialName("name")
    val name: String
)

@Serializable
data class DaySales(
    @SerialName("today")
    val today: String,
    @SerialName("items")
    val items: List<Sale>
)

@Serializable
data class Sale(
    @SerialName("product")
    val product: String,
    @SerialName("qty")
    val qty: Int,
    @SerialName("revenue")
    val revenue: Int
)

@Serializable
data class Weather(
    @SerialName("city")
    val city: String,
    @SerialName("temp")
    val temp: Int,
    @SerialName("condition")
    val condition: String
)