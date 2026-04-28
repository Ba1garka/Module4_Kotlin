package com.example.module6_2.presentation.ui.screen.list

import com.example.module6_2.domain.model.PrizeEntity

sealed interface PhotoListState {
    data object Loading : PhotoListState
    data class Success(val photos: List<PrizeEntity>) : PhotoListState
    data class Error(val message: String) : PhotoListState
}