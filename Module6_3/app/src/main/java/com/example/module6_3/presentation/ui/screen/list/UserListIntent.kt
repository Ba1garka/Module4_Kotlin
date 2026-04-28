package com.example.module6_3.presentation.ui.screen.list

sealed interface UserListIntent {
    data object LoadUsers : UserListIntent
}