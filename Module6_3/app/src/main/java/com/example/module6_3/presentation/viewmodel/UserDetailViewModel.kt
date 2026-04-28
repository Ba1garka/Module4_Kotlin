package com.example.module6_3.presentation.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.module6_3.data.repository.UserRepositoryImpl
import com.example.module6_3.data.source.TokenDataStore
import com.example.module6_3.data.source.UserDataSource
import com.example.module6_3.domain.model.UserEntity
import com.example.module6_3.domain.usecase.GetUserDetailUseCase
import com.example.module6_3.domain.usecase.LogoutUseCase
import com.example.module6_3.presentation.ui.screen.detail.UserDetailState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class UserDetailViewModel() : ViewModel() {

    private val tokenDataStore = TokenDataStore()
    private val getUserDetailUseCase = GetUserDetailUseCase(
        UserRepositoryImpl(UserDataSource())
    )
    private val logoutUseCase = LogoutUseCase(tokenDataStore)

    private val _state = MutableStateFlow<UserDetailState>(UserDetailState.Loading)
    val state: StateFlow<UserDetailState> = _state.asStateFlow()


    fun loadUser(userId: Int) {

        viewModelScope.launch {
            _state.value = UserDetailState.Loading

            val token = tokenDataStore.tokenFlow.first()

            if (token == null) {
                _state.value = UserDetailState.Error("Токен не найден")
                return@launch
            }

            val result = getUserDetailUseCase(token, userId)

            result.onSuccess { user ->
                _state.value = UserDetailState.Success(user)
            }.onFailure { error ->
                _state.value = UserDetailState.Error(error.message ?: "Ошибка загрузки")
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            logoutUseCase()
        }
    }
}