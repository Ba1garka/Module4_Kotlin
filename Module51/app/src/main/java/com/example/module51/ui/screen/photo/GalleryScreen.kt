package com.example.module51.ui.screen.photo

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.module51.domain.photo.PhotoEntity

@Composable
fun GalleryScreen(
    navController: NavController,
    viewModel: PhotoViewModel
) {
    val state by viewModel.uiState.collectAsState()

    when (val currentState = state) {
        is PhotoState.Error -> GalleryErrorState(currentState, onRefresh = { viewModel.loadAllPhotos() })
        is PhotoState.Loading -> GalleryLoadingState()
        is PhotoState.Content -> GalleryContentState(viewModel, currentState, navController)
    }
}

@Composable
private fun GalleryLoadingState() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(modifier = Modifier.size(48.dp))
    }
}

@Composable
private fun GalleryErrorState(state: PhotoState.Error, onRefresh: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(state.reason)
            Spacer(modifier = Modifier.size(16.dp))
            Button(onClick = onRefresh) { Text("Обновить") }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun GalleryContentState(
    viewModel: PhotoViewModel,
    state: PhotoState.Content,
    navController: NavController
) {
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val exportResult by viewModel.exportResult.collectAsState()

    LaunchedEffect(exportResult) {
        when (exportResult) {
            true -> {
                snackbarHostState.showSnackbar("Фото добавлено в галерею")
                viewModel.clearExportResult()
            }
            false -> {
                snackbarHostState.showSnackbar("Ошибка при экспорте")
                viewModel.clearExportResult()
            }
            null -> {}
        }
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate("camera")
                }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Сделать фото")
            }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Column(
            modifier = Modifier.fillMaxSize().padding(paddingValues).padding(horizontal = 16.dp)
        ) {
            Text(
                text = "Моя галерея",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp)
            )

            if (state.photos.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "У вас пока нет фото",
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Button(
                            onClick = {
                                navController.navigate("camera")
                            }
                        ) {
                            Text("Сделать первое фото")
                        }
                    }
                }
            }
            else {

                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(bottom = 80.dp)
                ) {
                    items(state.photos, key = { it.path }) { photo ->
                        PhotoCard(
                            photo = photo,
                            onDelete = {
                                viewModel.onIntent(PhotoIntent.DeletePhoto(photo))
                                Toast.makeText(context, "Фото удалено", Toast.LENGTH_SHORT).show()
                            },
                            onExport = {
                                viewModel.onIntent(PhotoIntent.ExportPhoto(photo))
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PhotoCard(
    photo: PhotoEntity,
    onDelete: () -> Unit,
    onExport: () -> Unit
) {
    var showContextMenu by remember { mutableStateOf(false) }

    if (showContextMenu) {
        DropdownMenu(
            expanded = true,
            onDismissRequest = { showContextMenu = false }
        ) {
            DropdownMenuItem(
                text = { Text("Удалить", color = MaterialTheme.colorScheme.error) },
                onClick = {
                    onDelete()
                    showContextMenu = false
                },
                leadingIcon = {
                    Icon(Icons.Default.Delete, contentDescription = null, tint = MaterialTheme.colorScheme.error)
                }
            )
            DropdownMenuItem(
                text = { Text("Экспорт в галерею") },
                onClick = {
                    onExport()
                    showContextMenu = false
                },
                leadingIcon = {
                    Icon(Icons.Default.Share, contentDescription = null)
                }
            )
        }
    }

    Box(
        modifier = Modifier.size(110.dp).clip(RoundedCornerShape(12.dp))
    ) {
        AsyncImage(
            model = photo.file,
            contentDescription = "Фото",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        IconButton(
            onClick = { showContextMenu = true },
            modifier = Modifier.align(Alignment.TopEnd).size(28.dp)
        ) {
            Icon(
                Icons.Default.Share,
                contentDescription = "Меню",
                tint = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}