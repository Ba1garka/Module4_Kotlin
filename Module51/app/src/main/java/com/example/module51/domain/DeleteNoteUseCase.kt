package com.example.module51.domain

import com.example.module51.data.NoteRepository


class DeleteNoteUseCase(
    private val noteRepository: NoteRepository
) {
    suspend operator fun invoke(fileName: String): Result<Unit> {
        return runCatching {
            noteRepository.deleteNote(fileName)
        }
    }
}