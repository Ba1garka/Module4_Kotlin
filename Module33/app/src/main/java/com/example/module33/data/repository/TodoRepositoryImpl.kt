package com.example.module33.data.repository

import android.content.Context
import com.example.module33.data.local.TodoDatabase
import com.example.module33.data.local.TodoJsonDataSource
import com.example.module33.domain.model.TodoEntity
import com.example.module33.domain.model.TodoItem
import com.example.module33.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TodoRepositoryImpl @Inject constructor(
    private val context: Context,
    private val jsonDataSource: TodoJsonDataSource
) : TodoRepository {

    private val database = TodoDatabase.getDatabase(context)
    private val dao = database.todoDao()

    private var isInitialized = false


    private suspend fun ensureInitialized() {
        if (isInitialized) return

        val existingTodos = dao.getAllTodos().firstOrNull()
        if (existingTodos.isNullOrEmpty()) {
            val todosFromJson = jsonDataSource.getTodos().map { dto ->
                TodoEntity(
                    title = dto.title,
                    description = dto.description,
                    isCompleted = dto.isCompleted
                )
            }
            todosFromJson.forEach { dao.insertTodo(it) }
        }
        isInitialized = true
    }

    override fun getTodos(): Flow<List<TodoItem>> {
        return dao.getAllTodos().onStart {
            ensureInitialized()
        }.map { entities ->
            entities.map { it.toTodoItem() }
        }
    }

    override suspend fun getTodoById(id: Int): TodoItem? {
        ensureInitialized()
        return dao.getTodoById(id)?.toTodoItem()
    }

    override suspend fun addTodo(title: String, description: String): TodoItem {
        ensureInitialized()
        val entity = TodoEntity(title = title, description = description, isCompleted = false)
        dao.insertTodo(entity)
        val newEntity = dao.getTodoById(entity.id) ?: entity
        return newEntity.toTodoItem()
    }

    override suspend fun updateTodo(todo: TodoItem) {
        ensureInitialized()
        dao.updateTodo(TodoEntity.fromTodoItem(todo))
    }

    override suspend fun deleteTodo(todo: TodoItem) {
        ensureInitialized()
        dao.deleteTodo(TodoEntity.fromTodoItem(todo))
    }

    override suspend fun toggleTodo(id: Int) {
        ensureInitialized()
        val entity = dao.getTodoById(id) ?: return
        dao.updateTodo(entity.copy(isCompleted = !entity.isCompleted))
    }

}