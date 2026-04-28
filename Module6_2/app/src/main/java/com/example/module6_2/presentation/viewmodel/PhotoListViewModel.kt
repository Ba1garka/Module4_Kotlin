package com.example.module6_2.presentation.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.module6_2.data.repository.PrizeRepositoryImpl
import com.example.module6_2.data.source.PrizeDataSource
import com.example.module6_2.domain.usecase.GetPrizesUseCase
import com.example.module6_2.presentation.ui.screen.list.PhotoListState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PhotoListViewModel : ViewModel() {

    private val getPrizesUseCase = GetPrizesUseCase(
        PrizeRepositoryImpl(PrizeDataSource())
    )

    private val _state = MutableStateFlow<PhotoListState>(PhotoListState.Loading)
    val state: StateFlow<PhotoListState> = _state.asStateFlow()

    init {
        loadPrizes()
    }

    fun loadPrizes() {
        viewModelScope.launch {
            _state.value = PhotoListState.Loading

            val result = getPrizesUseCase()

            result.onSuccess { prizes ->
                _state.value = PhotoListState.Success(prizes)
            }.onFailure { error ->
                _state.value = PhotoListState.Error(error.message ?: "Ошибка загрузки")
            }
        }
    }

    fun refresh() {
        loadPrizes()
    }
}