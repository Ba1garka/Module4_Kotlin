package com.example.module33.data.local


import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.module33.domain.model.TodoEntity

@Database(
    entities = [TodoEntity::class],
    version = 1,
    exportSchema = false
)
abstract class TodoDatabase : RoomDatabase() {

    abstract fun todoDao(): TodoDao

    companion object {
        @Volatile
        private var INSTANCE: TodoDatabase? = null

        fun getDatabase(context: Context): TodoDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    TodoDatabase::class.java,
                    "todo_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}

//про Volatile - Запрещает кэширование переменной 
//то есть когда мы вызываем параллельно функции использующие room
//то операции могут быть в разных потоках и может возникнуть путаница
//с тем что потоки не ждут друг друга и гонка данных
// все операции кешируются , у разных потоков разный кеш и из этих разных кешей они не видят операции друг друга
