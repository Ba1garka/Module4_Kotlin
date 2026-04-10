package com.example.module51.ui.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.module51.data.NoteDataSource
import com.example.module51.data.NoteRepository
import com.example.module51.domain.DeleteNoteUseCase
import com.example.module51.domain.GetNoteByFileNameUseCase
import com.example.module51.domain.GetNotesUseCase
import com.example.module51.domain.NoteEntity
import com.example.module51.domain.SaveNoteUseCase
import com.example.module51.domain.UpdateNoteUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class NoteViewModel : ViewModel() {
    private val getNotesUseCase = GetNotesUseCase(
        noteRepository = NoteRepository(NoteDataSource())
    )
    private val saveNoteUseCase = SaveNoteUseCase(
        noteRepository = NoteRepository(NoteDataSource())
    )
    private val updateNoteUseCase = UpdateNoteUseCase(
        noteRepository = NoteRepository(NoteDataSource())
    )
    private val deleteNoteUseCase = DeleteNoteUseCase(
        noteRepository = NoteRepository(NoteDataSource())
    )
    private val getNoteByFileNameUseCase = GetNoteByFileNameUseCase(
        noteRepository = NoteRepository(NoteDataSource())
    )

    private val _uiState: MutableStateFlow<NoteState> = MutableStateFlow(NoteState.Loading)
    val uiState: StateFlow<NoteState> = _uiState.asStateFlow()

    private val _selectedNote = MutableStateFlow<NoteEntity?>(null)
    val selectedNote: StateFlow<NoteEntity?> = _selectedNote.asStateFlow()

    init {
        loadAllNotes()
    }

    fun loadAllNotes() {
        viewModelScope.launch {
            _uiState.emit(NoteState.Loading)
            getNotesUseCase.invoke().fold(
                onSuccess = { notes ->
                    _uiState.emit(NoteState.Content(notes))
                },
                onFailure = { error ->
                    _uiState.emit(NoteState.Error(error.message.orEmpty()))
                }
            )
        }
    }

    fun onIntent(intent: NoteIntent) {
        when (intent) {
            is NoteIntent.Save -> {
                viewModelScope.launch {
                    saveNoteUseCase.invoke(intent.title, intent.content).fold(
                        onSuccess = { newNote ->
                            val currentState = _uiState.value
                            if (currentState is NoteState.Content) {
                                _uiState.emit(NoteState.Content(listOf(newNote) + currentState.notes))
                            }
                        },
                        onFailure = { error ->
                            _uiState.emit(NoteState.Error(error.message.orEmpty()))
                        }
                    )
                }
            }
            is NoteIntent.Update -> {
                viewModelScope.launch {
                    updateNoteUseCase.invoke(intent.fileName, intent.title, intent.content).fold(
                        onSuccess = { updatedNote ->
                            val currentState = _uiState.value
                            if (currentState is NoteState.Content) {
                                val updatedNotes = currentState.notes.map { note ->
                                    if (note.fileName == intent.fileName) updatedNote else note
                                }
                                _uiState.emit(NoteState.Content(updatedNotes))
                            }
                        },
                        onFailure = { error ->
                            _uiState.emit(NoteState.Error(error.message.orEmpty()))
                        }
                    )
                }
            }
            is NoteIntent.Delete -> {
                viewModelScope.launch {
                    deleteNoteUseCase.invoke(intent.note.fileName).fold(
                        onSuccess = {
                            val currentState = _uiState.value
                            if (currentState is NoteState.Content) {
                                val updatedNotes = currentState.notes.filter { it.fileName != intent.note.fileName }
                                _uiState.emit(NoteState.Content(updatedNotes))
                            }
                        },
                        onFailure = { error ->
                            _uiState.emit(NoteState.Error(error.message.orEmpty()))
                        }
                    )
                }
            }
            is NoteIntent.SelectNote -> {
                viewModelScope.launch {
                    getNoteByFileNameUseCase.invoke(intent.fileName).fold(
                        onSuccess = { note ->
                            _selectedNote.emit(note)
                        },
                        onFailure = {
                            _selectedNote.emit(null)
                        }
                    )
                }
            }
        }
    }
}