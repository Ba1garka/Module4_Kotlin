package com.example.module51.domain

import com.example.module51.domain.NoteEntity
import com.example.module51.data.NoteRepository

class SaveNoteUseCase(
    private val noteRepository: NoteRepository
) {
    suspend operator fun invoke(title: String, content: String): Result<NoteEntity> {
        return runCatching {
            noteRepository.saveNote(title, content)
        }
    }
}