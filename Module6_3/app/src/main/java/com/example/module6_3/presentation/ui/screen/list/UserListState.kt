package com.example.module6_3.presentation.ui.screen.list

import com.example.module6_3.domain.model.UserEntity

sealed interface UserListState {
    data object Loading : UserListState
    data class Success(val users: List<UserEntity>) : UserListState
    data class Error(val message: String) : UserListState
}