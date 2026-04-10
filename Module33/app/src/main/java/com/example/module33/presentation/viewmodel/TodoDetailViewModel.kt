package com.example.module33.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.module33.domain.model.TodoItem
import com.example.module33.domain.usecase.DeleteTodoUseCase
import com.example.module33.domain.usecase.GetTodoByIdUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TodoDetailViewModel @Inject constructor(
    private val getTodoByIdUseCase: GetTodoByIdUseCase,
    private val deleteTodoUseCase: DeleteTodoUseCase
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

    fun deleteTodo(onDeleted: () -> Unit) {
        viewModelScope.launch {
            val currentTodo = _todo.value ?: return@launch
            deleteTodoUseCase(currentTodo)
            onDeleted()
        }
    }
}