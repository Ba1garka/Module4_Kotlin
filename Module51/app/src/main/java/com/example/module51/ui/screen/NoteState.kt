package com.example.module51.ui.screen

import com.example.module51.domain.NoteEntity


sealed interface NoteState {
    data class Error(val reason: String) : NoteState
    data object Loading : NoteState
    data class Content(val notes: List<NoteEntity>) : NoteState
}