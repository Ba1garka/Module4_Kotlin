package com.example.module51.ui.screen

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteEditorScreen(
    navController: NavController,
    noteFileName: String,
    viewModel: NoteViewModel
) {
    val context = LocalContext.current
    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(true) }
    var isSaving by remember { mutableStateOf(false) }

    LaunchedEffect(noteFileName) {
        if (noteFileName.isNotEmpty()) {
            viewModel.onIntent(NoteIntent.SelectNote(noteFileName))
            viewModel.selectedNote.collect { note ->
                if (note != null && note.fileName == noteFileName) {
                    title = note.title
                    content = note.content
                    isLoading = false
                } else if (note == null && isLoading) {
                    isLoading = false
                }
            }
        } else {
            isLoading = false
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (noteFileName.isEmpty()) "Новая запись" else "Редактирование") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Назад")
                    }
                },
                actions = {
                    // кнопка cохранить
                    IconButton(
                        onClick = {
                            if (content.isNotBlank() && !isSaving) {
                                isSaving = true
                                if (noteFileName.isEmpty()) {
                                    viewModel.onIntent(NoteIntent.Save(title, content))
                                    Toast.makeText(context, "Сохранено", Toast.LENGTH_SHORT).show()
                                } else {
                                    viewModel.onIntent(NoteIntent.Update(noteFileName, title, content))
                                    Toast.makeText(context, "Обновлено", Toast.LENGTH_SHORT).show()
                                }
                                isSaving = false
                                navController.navigateUp()
                            } else if (content.isBlank()) {
                                Toast.makeText(context, "Введите текст заметки", Toast.LENGTH_SHORT).show()
                            }
                        },
                        enabled = !isSaving
                    ) {
                        if (isSaving) {
                            CircularProgressIndicator(modifier = Modifier.size(24.dp))
                        } else {
                            Icon(Icons.Default.Save, contentDescription = "Сохранить")
                        }
                    }
                }
            )
        }
    ) { paddingValues ->
        if (isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            Column(
                modifier = Modifier.fillMaxSize().padding(paddingValues).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Заголовок") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                OutlinedTextField(
                    value = content,
                    onValueChange = { content = it },
                    label = { Text("Текст заметки") },
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    minLines = 10,
                    maxLines = 30
                )
            }
        }
    }
}