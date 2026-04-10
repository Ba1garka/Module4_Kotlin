package com.example.module51.domain

import com.example.module51.domain.NoteEntity
import com.example.module51.data.NoteRepository

class GetNotesUseCase(
    private val noteRepository: NoteRepository
) {
    suspend operator fun invoke(): Result<List<NoteEntity>> {
        return runCatching {
            noteRepository.getAllNotes()
        }
    }
}