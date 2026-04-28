package com.example.module6_1.presentation.ui.screen.list

sealed interface PhotoListIntent {
    data object LoadPhotos : PhotoListIntent
    data object Refresh : PhotoListIntent
}