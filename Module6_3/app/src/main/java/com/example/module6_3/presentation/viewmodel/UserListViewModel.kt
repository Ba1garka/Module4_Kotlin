package com.example.module6_3.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.module6_3.data.repository.UserRepositoryImpl
import com.example.module6_3.data.source.TokenDataStore
import com.example.module6_3.data.source.UserDataSource
import com.example.module6_3.domain.usecase.GetUsersUseCase
import com.example.module6_3.presentation.ui.screen.list.UserListState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class UserListViewModel() : ViewModel() {

    private val tokenDataStore = TokenDataStore()
    private val getUsersUseCase = GetUsersUseCase(
        UserRepositoryImpl(UserDataSource())
    )

    private val _state = MutableStateFlow<UserListState>(UserListState.Loading)
    val state: StateFlow<UserListState> = _state.asStateFlow()

    fun loadUsers() {
        viewModelScope.launch {
            _state.value = UserListState.Loading

            val token = tokenDataStore.tokenFlow.first()

            if (token == null) {
                _state.value = UserListState.Error("Токен не найден. Войдите заново.")
                return@launch
            }

            val result = getUsersUseCase(token)

            result.onSuccess { users ->
                _state.value = UserListState.Success(users)
            }.onFailure { error ->
                val message = when {
                    error.message?.contains("401") == true -> "Сессия истекла. Войдите заново."
                    error.message?.contains("UnknownHost") == true -> "Нет соединения с интернетом"
                    else -> error.message ?: "Ошибка загрузки"
                }
                _state.value = UserListState.Error(message)
            }
        }
    }

    fun refresh() {
        loadUsers()
    }
}