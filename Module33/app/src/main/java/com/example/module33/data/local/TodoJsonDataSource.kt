package com.example.module33.data.local

import android.content.Context
import com.example.module33.data.model.TodoItemDto
import com.google.firebase.crashlytics.buildtools.reloc.com.google.common.reflect.TypeToken
import com.google.gson.Gson
import javax.inject.Inject

class TodoJsonDataSource @Inject constructor(private val context: Context) {
    private val gson = Gson()

    fun getTodos(): List<TodoItemDto> {
        val json = context.assets.open("todos.json").bufferedReader().use {
            it.readText()
        }
        val type = object : TypeToken<List<TodoItemDto>>() {}.type
        return gson.fromJson(json, type) ?: emptyList()
    }
}