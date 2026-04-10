package com.example.module51.domain

import android.text.format.DateFormat
import java.util.Date

data class NoteEntity(
    val fileName: String,
    val title: String,
    val content: String,
    val timestamp: Long,
    val previewText: String
) {
    val formattedDate: String = DateFormat.format("dd.MM.yyyy HH:mm", Date(timestamp)).toString()
}