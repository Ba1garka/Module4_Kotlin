package com.example.module41


import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay

import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import java.io.IOException

class PostRepository() {

    private var allPosts: List<PostDTO> = emptyList()
    private var allComments: List<CommentDTO> = emptyList()

    suspend fun loadPosts(): List<PostDTO> = withContext(Dispatchers.IO) {
        if (allPosts.isNotEmpty()) return@withContext allPosts

        try {
            val jsonString = App.context.resources.openRawResource(R.raw.social_posts)
                .bufferedReader()
                .use { it.readText() }

            allPosts = Json.decodeFromString(jsonString)
            allPosts
        } catch (e: IOException) {
            e.printStackTrace()
            emptyList()
        }
    }

    suspend fun loadComments(): List<CommentDTO> = withContext(Dispatchers.IO) {
        if (allComments.isNotEmpty()) return@withContext allComments

        try {
            val jsonString = App.context.resources.openRawResource(R.raw.comments)
                .bufferedReader()
                .use { it.readText() }

            allComments = Json.decodeFromString(jsonString)
            allComments
        } catch (e: IOException) {
            e.printStackTrace()
            emptyList()
        }
    }

    suspend fun loadAvatar(avatarUrl: String): String = withContext(Dispatchers.IO) {
        delay((500..1500).random().toLong())

        if ((1..10).random() == 1) {
            throw IOException("Failed to load avatar")
        }

        avatarUrl
    }

    suspend fun loadCommentsForPost(postId: Int, allComments: List<CommentDTO>): List<CommentDTO> = withContext(Dispatchers.Default) {

        delay((300..800).random().toLong())

        if ((1..10).random() == 1) {
            throw IOException("Failed to load comments")
        }

        allComments.filter { it.postId == postId }
    }
}