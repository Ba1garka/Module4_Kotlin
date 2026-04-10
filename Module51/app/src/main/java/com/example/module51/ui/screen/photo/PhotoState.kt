package com.example.module51.ui.screen.photo

import com.example.module51.domain.photo.PhotoEntity


sealed interface PhotoState {
    data class Error(val reason: String) : PhotoState
    data object Loading : PhotoState
    data class Content(val photos: List<PhotoEntity>) : PhotoState
}