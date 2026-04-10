package com.example.module51.ui.screen

import com.example.module51.domain.NoteEntity


sealed interface NoteIntent {
    data class Save(val title: String, val content: String) : NoteIntent
    data class Update(val fileName: String, val title: String, val content: String) : NoteIntent
    data class Delete(val note: NoteEntity) : NoteIntent
    data class SelectNote(val fileName: String) : NoteIntent
}