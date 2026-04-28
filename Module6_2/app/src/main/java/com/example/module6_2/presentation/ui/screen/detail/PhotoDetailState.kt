package com.example.module6_2.presentation.ui.screen.detail

import com.example.module6_2.domain.model.PrizeEntity


sealed interface PhotoDetailState {
    data object Loading : PhotoDetailState
    data class Success(val photo: PrizeEntity, val isFavorite: Boolean) : PhotoDetailState
    data class Error(val message: String) : PhotoDetailState
    data object FavoriteLoading : PhotoDetailState
}