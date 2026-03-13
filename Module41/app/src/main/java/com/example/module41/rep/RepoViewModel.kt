package com.example.module41.rep

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

class RepoViewModel() : ViewModel() {

    private val loadReposUseCase = LoadReposUseCase(
        repository = RepoRepository()
    )

    private val searchReposUseCase = SearchReposUseCase(
        repository = RepoRepository()
    )

    private val _uiState = MutableStateFlow<RepoSearchState>(RepoSearchState.Loading)
    val uiState: StateFlow<RepoSearchState> = _uiState.asStateFlow()

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    private var searchJob: Job? = null

    init {
        loadRepos()
    }

    private fun loadRepos() {
        viewModelScope.launch {
            _uiState.value = RepoSearchState.Loading

            loadReposUseCase().fold(
                onSuccess = { repos ->
                    _uiState.value = RepoSearchState.Content(repos)
                },
                onFailure = { error ->
                    _uiState.value = RepoSearchState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }

    fun onQueryChanged(newQuery: String) {
        _query.value = newQuery

        // Отменяем предыдущий поиск
        searchJob?.cancel()

        // Запускаем новый с debounce
        searchJob = viewModelScope.launch {
            delay(500) // debounce

            if (newQuery.isBlank()) {
                // Возвращаем все репозитории при пустом запросе
                val currentState = _uiState.value
                if (currentState is RepoSearchState.Content) {
                    _uiState.value = currentState.copy(query = "")
                }
                return@launch
            }

            _uiState.value = RepoSearchState.Loading

            searchReposUseCase(newQuery)
                .catch { e ->
                    _uiState.value = RepoSearchState.Error(e.message ?: "Search error")
                }
                .onEach { result ->
                    result.fold(
                        onSuccess = { repos ->
                            _uiState.value = if (repos.isEmpty()) {
                                RepoSearchState.Empty
                            } else {
                                RepoSearchState.Content(repos, newQuery)
                            }
                        },
                        onFailure = { error ->
                            _uiState.value = RepoSearchState.Error(error.message ?: "Search error")
                        }
                    )
                }
                .launchIn(viewModelScope)
        }
    }

    fun clearSearch() {
        searchJob?.cancel()
        _query.value = ""

        val currentState = _uiState.value
        if (currentState is RepoSearchState.Content) {
            _uiState.value = currentState.copy(query = "")
        }
    }
}