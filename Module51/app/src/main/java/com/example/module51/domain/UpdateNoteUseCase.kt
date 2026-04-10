package com.example.module51.domain

import com.example.module51.data.NoteRepository


class UpdateNoteUseCase(
    private val noteRepository: NoteRepository
) {
    suspend fun invoke(fileName: String, title: String, content: String): Result<NoteEntity> {
        return runCatching {
            noteRepository.updateNote(fileName, title, content)
        }
    }
}