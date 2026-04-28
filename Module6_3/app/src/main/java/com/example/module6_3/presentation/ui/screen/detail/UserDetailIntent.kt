package com.example.module6_3.presentation.ui.screen.detail

sealed interface UserDetailIntent {
    data class LoadUser(val userId: Int) : UserDetailIntent
    data object Logout : UserDetailIntent
}