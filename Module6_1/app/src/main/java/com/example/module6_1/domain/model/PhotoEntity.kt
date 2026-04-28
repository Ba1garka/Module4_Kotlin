package com.example.module6_1.domain.model

data class PhotoEntity (
    val id: String,
    val author: String,
//    val width: Int,
//    val height: Int,
    val imageUrl: String,
    val thumbnailUrl: String
)