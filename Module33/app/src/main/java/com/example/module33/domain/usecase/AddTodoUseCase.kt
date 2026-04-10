package com.example.module33.domain.usecase


import com.example.module33.domain.model.TodoItem
import com.example.module33.domain.repository.TodoRepository
import javax.inject.Inject

class AddTodoUseCase @Inject constructor(
    private val repository: TodoRepository
) {
    suspend operator fun invoke(title: String, description: String): TodoItem {
        return repository.addTodo(title, description)
    }
}