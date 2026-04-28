package com.example.module6_1.presentation.ui.screen.detail

sealed interface PhotoDetailIntent {
    data class LoadPhoto(val photoId: String) : PhotoDetailIntent
    data class DownloadPhoto(val imageUrl: String, val photoId: String) : PhotoDetailIntent
    data object ResetDownloadState : PhotoDetailIntent
}