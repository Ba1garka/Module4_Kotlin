package com.example.module41

import kotlinx.serialization.Serializable

@Serializable
data class CommentDTO(
    val postId: Int,
    val id: Int,
    val name: String,
    val body: String
)