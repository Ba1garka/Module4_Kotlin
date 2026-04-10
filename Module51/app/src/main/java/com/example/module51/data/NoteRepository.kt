package com.example.module51.data

import com.example.module51.domain.NoteEntity

class NoteRepository(
    private val noteDataSource: NoteDataSource
) {
    suspend fun getAllNotes(): List<NoteEntity> {
        return noteDataSource.getAllNotes()
    }

    suspend fun saveNote(title: String, content: String): NoteEntity {
        return noteDataSource.saveNote(title, content)
    }

    suspend fun updateNote(fileName: String, title: String, content: String): NoteEntity {
        return noteDataSource.updateNote(fileName, title, content)
    }

    suspend fun getNoteByFileName(fileName: String): NoteEntity {
        return noteDataSource.getNoteByFileName(fileName)
    }

    suspend fun deleteNote(fileName: String) {
        return noteDataSource.deleteNote(fileName)
    }
}