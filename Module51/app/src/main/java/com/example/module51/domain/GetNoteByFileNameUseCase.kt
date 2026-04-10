package com.example.module51.domain

import com.example.module51.data.NoteRepository


class GetNoteByFileNameUseCase(
    private val noteRepository: NoteRepository
) {
    suspend operator fun invoke(fileName: String): Result<NoteEntity> {
        return runCatching {
            noteRepository.getNoteByFileName(fileName)
        }
    }
}