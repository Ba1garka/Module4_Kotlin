package com.example.module51.data

import com.example.module51.App
import com.example.module51.domain.NoteEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

class NoteDataSource {
    private val notesDir: File = App.context.filesDir

    suspend fun getAllNotes(): List<NoteEntity> = withContext(Dispatchers.IO) {
        val files = notesDir.listFiles { file ->
            file.isFile && file.extension == "txt"
        } ?: emptyArray()

        files.mapNotNull { file ->
            readNoteFromFile(file)
        }.sortedByDescending { it.timestamp }
    }

    suspend fun saveNote(
        title: String,
        content: String
    ): NoteEntity = withContext(Dispatchers.IO) {
        val timestamp = System.currentTimeMillis()
        val fileName = generateFileName(timestamp, title)
        val file = File(notesDir, fileName)
        val previewText = content.take(40).replace("\n", " ")

        val noteContent = buildString {
            appendLine("TITLE: $title")
            appendLine("TIMESTAMP: $timestamp")
            appendLine("PREVIEW: $previewText")
            appendLine("CONTENT")
            append(content)
        }

        file.writeText(noteContent)

        NoteEntity(fileName, title, content, timestamp, previewText)
    }

    suspend fun updateNote(
        fileName: String,
        title: String,
        content: String
    ): NoteEntity = withContext(Dispatchers.IO) {
        val file = File(notesDir, fileName)
        if (!file.exists()) error("File not found: $fileName")

        val timestamp = extractTimestampFromFileName(fileName) ?: System.currentTimeMillis()
        val previewText = content.take(40).replace("\n", " ")

        val noteContent = buildString {
            appendLine("TITLE: $title")
            appendLine("TIMESTAMP: $timestamp")
            appendLine("PREVIEW: $previewText")
            appendLine("CONTENT")
            append(content)
        }

        file.writeText(noteContent)

        NoteEntity(fileName, title, content, timestamp, previewText)
    }

    suspend fun getNoteByFileName(fileName: String): NoteEntity = withContext(Dispatchers.IO) {
        val file = File(notesDir, fileName)
        if (!file.exists()) error("File not found: $fileName")
        readNoteFromFile(file) ?: error("Failed to parse note")
    }

    suspend fun deleteNote(fileName: String) = withContext(Dispatchers.IO) {
        val file = File(notesDir, fileName)
        if (!file.delete()) error("Failed to delete: $fileName")
    }

    private fun readNoteFromFile(file: File): NoteEntity? {
        return try {
            val content = file.readText()
            val title = extractTitle(content)
            val timestamp = extractTimestamp(content) ?: file.lastModified()
            val previewText = extractPreview(content)
            val fullContent = extractFullContent(content)

            NoteEntity(file.name, title, fullContent, timestamp, previewText)
        } catch (e: Exception) {
            null
        }
    }

    private fun generateFileName(timestamp: Long, title: String): String {
        val cleanTitle = title.take(30).replace(Regex("[^a-zA-Z0-9а-яА-Я ]"), "").replace(" ", "_")
        val titlePart = if (cleanTitle.isNotEmpty()) "_$cleanTitle" else ""
        return "${timestamp}${titlePart}.txt"
    }

    private fun extractTimestampFromFileName(fileName: String): Long? {
        return fileName.split("_").firstOrNull()?.toLongOrNull()
    }

    private fun extractTitle(content: String): String {
        val match = Regex("TITLE: (.*)").find(content)
        return match?.groupValues?.get(1)?.take(50) ?: "Без названия"
    }

    private fun extractTimestamp(content: String): Long? {
        val match = Regex("TIMESTAMP: (\\d+)").find(content)
        return match?.groupValues?.get(1)?.toLongOrNull()
    }

    private fun extractPreview(content: String): String {
        val match = Regex("PREVIEW: (.*)").find(content)
        return match?.groupValues?.get(1)?.take(40) ?: ""
    }

    private fun extractFullContent(content: String): String {
        val match = Regex("CONTENT\n(.*)").find(content)
        return match?.groupValues?.get(1)?.trim() ?: ""
    }
}