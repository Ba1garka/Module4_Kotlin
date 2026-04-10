package com.example.module33

import com.example.module33.data.local.TodoJsonDataSource
import com.example.module33.data.model.TodoItemDto
import com.example.module33.data.repository.TodoRepositoryImpl
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

@OptIn(ExperimentalCoroutinesApi::class)
class ToggleTodoTest {

    private lateinit var repository: TodoRepositoryImpl
    private val mockDataSource: TodoJsonDataSource = mock()

    @Before
    fun setup() {
        whenever(mockDataSource.getTodos()).thenReturn(
            listOf(
                TodoItemDto(1, "Task 1", "Desc 1", false),
                TodoItemDto(2, "Task 2", "Desc 2", true)
            )
        )
        repository = TodoRepositoryImpl(mockDataSource)
    }

    @Test
    fun toggleTodoChangesIsCompleted() = runTest {
        // Arrange
        val taskId = 1

        // Act - начальное состояние
        val initialTasks = repository.getTodos()
        val initialTask = initialTasks.find { it.id == taskId }
        assertFalse(initialTask?.isCompleted ?: true)

        // Act - меняем статус
        repository.toggleTodo(taskId)

        // Assert - проверяем изменение
        val updatedTasks = repository.getTodos()
        val updatedTask = updatedTasks.find { it.id == taskId }
        assertTrue(updatedTask?.isCompleted ?: false)
    }
}