package com.example.presentation.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LaureateApiDto(
    @SerialName("id")
    val id: String,
    @SerialName("fullName")
    val fullName: Map<String, String>? = null,
    @SerialName("orgName")
    val orgName: Map<String, String>? = null,
    @SerialName("portion")
    val portion: String?,
    @SerialName("motivation")
    val motivation: Map<String, String>?,
    @SerialName("portraitUrl")
    val portraitUrl: String? = null
)
