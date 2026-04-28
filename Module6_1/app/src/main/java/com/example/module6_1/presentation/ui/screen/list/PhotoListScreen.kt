package com.example.module6_1.presentation.ui.screen.list

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.module6_1.presentation.ui.component.PhotoGridItem
import com.example.module6_1.presentation.viewmodel.PhotoListViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhotoListScreen(
    navController: NavController,
    viewModel: PhotoListViewModel = viewModel()
) {
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Фотокаталог") },
                actions = {
                    IconButton(onClick = { viewModel.onIntent(PhotoListIntent.Refresh) }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Обновить")
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            when (state) {

                is PhotoListState.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                is PhotoListState.Error -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = (state as PhotoListState.Error).message,
                            color = MaterialTheme.colorScheme.error
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(onClick = { viewModel.onIntent(PhotoListIntent.Refresh) }) {
                            Text("Повторить")
                        }
                    }
                }

                is PhotoListState.Success -> {
                    val photos = (state as PhotoListState.Success).photos

                    if (photos.isEmpty()) {
                        Text(
                            text = "Нет фотографий",
                            modifier = Modifier.align(Alignment.Center)
                        )
                    } else {
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(2),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            contentPadding = PaddingValues(16.dp)
                        ) {
                            items(
                                count = photos.size,
                                key = { index -> photos[index].id }
                            ) { index ->
                                PhotoGridItem(
                                    photo = photos[index],
                                    onClick = {
                                        navController.navigate("photo_detail/${photos[index].id}")
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

