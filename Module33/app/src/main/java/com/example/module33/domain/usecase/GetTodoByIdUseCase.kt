package com.example.module33.domain.usecase

import com.example.module33.domain.model.TodoItem
import com.example.module33.domain.repository.TodoRepository
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject


class GetTodoByIdUseCase @Inject constructor(
    private val repository: TodoRepository
) {
    suspend operator fun invoke(id: Int): TodoItem? {
        val todos = repository.getTodos().firstOrNull() ?: return null
        return todos.find { it.id == id }
    }
}