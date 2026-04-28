package com.example.module6_1.presentation.ui.screen.list

import com.example.module6_1.domain.model.PhotoEntity

sealed interface PhotoListState {
    data object Loading : PhotoListState
    data class Success(val photos: List<PhotoEntity>) : PhotoListState
    data class Error(val message: String) : PhotoListState
}