package com.example.module33.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.module33.domain.model.TodoItem
import com.example.module33.domain.usecase.AddTodoUseCase
import com.example.module33.domain.usecase.GetTodoByIdUseCase
import com.example.module33.domain.usecase.UpdateTodoUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TodoFormViewModel @Inject constructor(
    private val addTodoUseCase: AddTodoUseCase,
    private val updateTodoUseCase: UpdateTodoUseCase,
    private val getTodoByIdUseCase: GetTodoByIdUseCase
) : ViewModel() {

    private val _todo = MutableStateFlow<TodoItem?>(null)
    val todo: StateFlow<TodoItem?> = _todo.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun loadTodo(id: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            _todo.value = getTodoByIdUseCase(id)
            _isLoading.value = false
        }
    }

    fun addTodo(title: String, description: String) {
        viewModelScope.launch {
            addTodoUseCase(title, description)
        }
    }

    fun updateTodo( title: String, description: String) {
        viewModelScope.launch {
            val currentTodo = _todo.value
            if (currentTodo != null) {
                val updatedTodo = currentTodo.copy(title = title, description = description)
                updateTodoUseCase(updatedTodo)
            }
        }
    }
}