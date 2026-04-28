package com.example.module6_1.presentation.ui.screen.detail

import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.module6_1.domain.model.PhotoEntity
import com.example.module6_1.presentation.ui.component.PhotoDetail
import com.example.module6_1.presentation.viewmodel.PhotoDetailViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhotoDetailScreen(
    navController: NavController,
    photoId: String,
    viewModel: PhotoDetailViewModel = viewModel()
) {
    val context = LocalContext.current
    val state by viewModel.state.collectAsState()


    LaunchedEffect(photoId) {
        viewModel.onIntent(PhotoDetailIntent.LoadPhoto(photoId))
    }

    // SAF лаунчер для создания документа
    val saveLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("image/jpeg")
    ) { uri ->
        uri?.let {
            viewModel.saveToUri(it)
        } ?: run {
            viewModel.clearTempFile()
            viewModel.onIntent(PhotoDetailIntent.ResetDownloadState)
        }
    }

    // Следим за готовностью временного файла
    LaunchedEffect(Unit) {
        viewModel.tempFileReady.collect { file ->
            saveLauncher.launch("Photo_${System.currentTimeMillis()}.jpg")
        }
    }

    LaunchedEffect(state) {
        when (state) {
            is PhotoDetailState.DownloadSuccess -> {
                Toast.makeText(context, "Фото сохранено!", Toast.LENGTH_LONG).show()
                viewModel.onIntent(PhotoDetailIntent.ResetDownloadState)
            }
            is PhotoDetailState.DownloadError -> {
                Toast.makeText(
                    context,
                    (state as PhotoDetailState.DownloadError).message,
                    Toast.LENGTH_SHORT
                ).show()
                viewModel.onIntent(PhotoDetailIntent.ResetDownloadState)
            }
            else -> {}
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Детали фото") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Назад")
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier.fillMaxSize().padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            when (state) {
                is PhotoDetailState.Loading -> {
                    CircularProgressIndicator()
                }

                is PhotoDetailState.Error -> {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = (state as PhotoDetailState.Error).message,
                            color = MaterialTheme.colorScheme.error
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(onClick = { viewModel.onIntent(PhotoDetailIntent.LoadPhoto(photoId)) }) {
                            Text("Повторить")
                        }
                    }
                }

                is PhotoDetailState.Success -> {
                    val photo = (state as PhotoDetailState.Success).photo
                    PhotoDetail(
                        photo = photo,
                        isDownloading = state is PhotoDetailState.Downloading,
                        onDownloadClick = {
                            viewModel.onIntent(
                                PhotoDetailIntent.DownloadPhoto(imageUrl = photo.imageUrl, photoId = photo.id)
                            )
                        }
                    )
                }

                is PhotoDetailState.Downloading -> {
                    val photo = currentPhoto(state)
                    if (photo != null) {
                        PhotoDetail(
                            photo = photo,
                            isDownloading = true,
                            onDownloadClick = {}
                        )
                    } else {
                        CircularProgressIndicator()
                    }
                }

                else -> {}
            }
        }
    }
}


@Composable
private fun currentPhoto(state: PhotoDetailState): PhotoEntity? {
    return when (state) {
        is PhotoDetailState.Success -> state.photo
        else -> null
    }
}