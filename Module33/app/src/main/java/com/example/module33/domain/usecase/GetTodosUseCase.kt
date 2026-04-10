package com.example.module33.domain.usecase

import com.example.module33.domain.model.TodoItem
import com.example.module33.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTodosUseCase @Inject constructor(
    private val repository: TodoRepository
) {
    operator fun invoke(): Flow<List<TodoItem>> = repository.getTodos()
}