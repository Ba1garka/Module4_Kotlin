package com.example.module41.rep

import kotlinx.serialization.Serializable

@Serializable
data class RepositoryDTO(
    val id: Long,
    val full_name: String,
    val description: String?,
    val stargazers_count: Int,
    val language: String?
)