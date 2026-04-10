package com.example.module33.domain.model


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "todos")
data class TodoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val description: String,
    val isCompleted: Boolean = false
) {
    fun toTodoItem(): TodoItem = TodoItem(
        id = id,
        title = title,
        description = description,
        isCompleted = isCompleted
    )

    companion object {
        fun fromTodoItem(item: TodoItem): TodoEntity = TodoEntity(
            id = item.id,
            title = item.title,
            description = item.description,
            isCompleted = item.isCompleted
        )
    }
}