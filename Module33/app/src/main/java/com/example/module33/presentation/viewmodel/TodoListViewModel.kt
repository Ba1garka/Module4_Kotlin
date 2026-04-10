package com.example.module33.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.module33.domain.model.TodoItem
import com.example.module33.domain.usecase.*
import com.example.module33.domain.usecase.GetColorEnabledUseCase
import com.example.module33.domain.usecase.SetColorEnabledUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TodoListViewModel @Inject constructor(
    private val getTodosUseCase: GetTodosUseCase,
    private val toggleTodoUseCase: ToggleTodoUseCase,
    private val getColorEnabledUseCase: GetColorEnabledUseCase,
    private val setColorEnabledUseCase: SetColorEnabledUseCase
) : ViewModel() {

    private val _todos = MutableStateFlow<List<TodoItem>>(emptyList())
    val todos: StateFlow<List<TodoItem>> = _todos.asStateFlow()

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _isColorEnabled = MutableStateFlow(true)
    val isColorEnabled: StateFlow<Boolean> = _isColorEnabled.asStateFlow()

    init {
        loadTodos()
        loadColorPreference()
    }

    private fun loadTodos() {
        viewModelScope.launch {
            _isLoading.value = true
            getTodosUseCase().collect { todoList ->
                _todos.value = todoList
                _isLoading.value = false
            }
        }
    }

    private fun loadColorPreference() {
        viewModelScope.launch {
            getColorEnabledUseCase().collect { enabled ->
                _isColorEnabled.value = enabled
            }
        }
    }

    fun toggleTodo(id: Int) {
        viewModelScope.launch {
            toggleTodoUseCase(id)
        }
    }

    fun toggleColorPreference() {
        viewModelScope.launch {
            setColorEnabledUseCase(!_isColorEnabled.value)
        }
    }
}