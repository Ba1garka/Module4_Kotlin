package com.example.module6_2.presentation.ui.screen.detail

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.module6_2.presentation.ui.component.PhotoDetail
import com.example.module6_2.presentation.viewmodel.PhotoDetailViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhotoDetailScreen(
    navController: NavController,
    photoId: String,
    viewModel: PhotoDetailViewModel = viewModel()
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(photoId) {
        viewModel.loadPhoto(photoId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Детали премии") },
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
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = (state as PhotoDetailState.Error).message,
                            color = MaterialTheme.colorScheme.error
                        )
                        Button(onClick = { viewModel.loadPhoto(photoId) }) {
                            Text("Повторить")
                        }
                    }
                }

                is PhotoDetailState.FavoriteLoading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                is PhotoDetailState.Success -> {
                    val successState = state as PhotoDetailState.Success
                    PhotoDetail(
                        photo = successState.photo,
                        isFavorite = successState.isFavorite,
                        isFavoriteLoading = state is PhotoDetailState.FavoriteLoading,
                        onFavoriteClick = {
                            viewModel.toggleFavorite(photoId, successState.isFavorite)
                        }
                    )
                }
            }
        }
    }
}