package com.example.module33

import com.example.module33.domain.model.TodoItem
import com.example.module33.domain.repository.TodoRepository
import com.example.module33.domain.usecase.GetTodosUseCase
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

@OptIn(ExperimentalCoroutinesApi::class)
class GetTodosUseCaseTest {

    private lateinit var getTodosUseCase: GetTodosUseCase
    private val mockRepository: TodoRepository = mock()

    @Before
    fun setup() {
        getTodosUseCase = GetTodosUseCase(mockRepository)
    }

    @Test
    fun getTodosUseCaseReturnsThreeTasks() = runTest {

        val expectedTasks = listOf(
            TodoItem(1, "Task 1", "Desc 1", false),
            TodoItem(2, "Task 2", "Desc 2", true),
            TodoItem(3, "Task 3", "Desc 3", false)
        )
        whenever(mockRepository.getTodos()).thenReturn(expectedTasks)

        val result = getTodosUseCase()

        assertEquals(3, result.size)
        assertEquals("Task 1", result[0].title)
        assertEquals("Task 2", result[1].title)
        assertEquals("Task 3", result[2].title)
    }
}