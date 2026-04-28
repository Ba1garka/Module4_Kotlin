package com.example.module6_1.presentation.ui.screen.detail

import com.example.module6_1.domain.model.PhotoEntity

sealed interface PhotoDetailState {
    data object Loading : PhotoDetailState
    data class Success(val photo: PhotoEntity) : PhotoDetailState
    data class Error(val message: String) : PhotoDetailState
    data object Downloading : PhotoDetailState
    data object DownloadSuccess : PhotoDetailState
    data class DownloadError(val message: String) : PhotoDetailState
}