package com.example.module41

import kotlinx.serialization.Serializable

@Serializable
data class PostDTO(
    val id: Int,
    val userId: Int,
    val title: String,
    val body: String,
    val avatarUrl: String
)

sealed class AvatarState {
    object Loading : AvatarState()
    data class Success(val url: String) : AvatarState()
    object Error : AvatarState()
}

sealed class CommentsState {
    object Loading : CommentsState()
    data class Success(val comments: List<CommentDTO>) : CommentsState()
    object Error : CommentsState()
}

data class PostState(
    val post: PostDTO,
    val avatar: AvatarState = AvatarState.Loading,
    val comments: CommentsState = CommentsState.Loading
)