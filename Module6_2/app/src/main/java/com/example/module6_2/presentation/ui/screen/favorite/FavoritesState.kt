package com.example.module6_2.presentation.ui.screen.favorite

import com.example.module6_2.domain.model.PrizeEntity

sealed interface FavoritesState {
    data object Loading : FavoritesState
    data class Success(val favorites: List<PrizeEntity>) : FavoritesState
    data class Error(val message: String) : FavoritesState
}