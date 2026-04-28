package com.example.module6_2.presentation.ui.screen.list

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.module6_2.presentation.ui.component.PhotoGridItem
import com.example.module6_2.presentation.viewmodel.PhotoListViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhotoListScreen(
    navController: NavController,
    viewModel: PhotoListViewModel = viewModel()
) {
    val state by viewModel.state.collectAsState()


    var selectedYear by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("") }
    var isYearDropdownExpanded by remember { mutableStateOf(false) }
    var isCategoryDropdownExpanded by remember { mutableStateOf(false) }


    val availableYears = remember(state) {
        if (state is PhotoListState.Success) {
            (state as PhotoListState.Success).photos.map { it.awardYear }.distinct().sortedDescending()
        } else emptyList()
    }

    val availableCategories = remember(state) {
        if (state is PhotoListState.Success) {
            (state as PhotoListState.Success).photos.map { it.category }.distinct().sorted()
        } else emptyList()
    }


    val filteredPhotos = remember(state, selectedYear, selectedCategory) {
        if (state is PhotoListState.Success) {
            var photos = (state as PhotoListState.Success).photos
            if (selectedYear.isNotEmpty()) {
                photos = photos.filter { it.awardYear == selectedYear }
            }
            if (selectedCategory.isNotEmpty()) {
                photos = photos.filter { it.category == selectedCategory }
            }
            photos
        } else emptyList()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Нобелевские премии") },
                actions = {
                    IconButton(
                        onClick = {
                        navController.navigate("favorites")
                    }) {
                        Icon(Icons.Default.Favorite, contentDescription = "Избранное")
                    }
                    IconButton(
                        onClick = { viewModel.refresh() }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Обновить")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column( modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            Card(
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(text = "Фильтры", style = MaterialTheme.typography.titleSmall)

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        ExposedDropdownMenuBox(
                            expanded = isYearDropdownExpanded,
                            onExpandedChange = { isYearDropdownExpanded = it },
                            modifier = Modifier.weight(1f)
                        ) {
                            OutlinedTextField(
                                value = if (selectedYear.isEmpty()) "Все годы" else selectedYear,
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("Год") },
                                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isYearDropdownExpanded) },
                                modifier = Modifier.weight(1f).menuAnchor()
                            )
                            ExposedDropdownMenu(
                                expanded = isYearDropdownExpanded,
                                onDismissRequest = { isYearDropdownExpanded = false }
                            ) {
                                DropdownMenuItem(
                                    text = { Text("Все годы") },
                                    onClick = {
                                        selectedYear = ""
                                        isYearDropdownExpanded = false
                                    }
                                )
                                availableYears.forEach { year ->
                                    DropdownMenuItem(
                                        text = { Text(year) },
                                        onClick = {
                                            selectedYear = year
                                            isYearDropdownExpanded = false
                                        }
                                    )
                                }
                            }
                        }

                        // Фильтр по категории
                        ExposedDropdownMenuBox(
                            expanded = isCategoryDropdownExpanded,
                            onExpandedChange = { isCategoryDropdownExpanded = it },
                            modifier = Modifier.weight(1f)
                        ) {
                            OutlinedTextField(
                                value = if (selectedCategory.isEmpty()) "Все категории" else selectedCategory,
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("Категория") },
                                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isCategoryDropdownExpanded) },
                                modifier = Modifier.weight(1f).menuAnchor()
                            )
                            ExposedDropdownMenu(
                                expanded = isCategoryDropdownExpanded,
                                onDismissRequest = { isCategoryDropdownExpanded = false }
                            ) {
                                DropdownMenuItem(
                                    text = { Text("Все категории") },
                                    onClick = {
                                        selectedCategory = ""
                                        isCategoryDropdownExpanded = false
                                    }
                                )
                                availableCategories.forEach { category ->
                                    DropdownMenuItem(
                                        text = { Text(category) },
                                        onClick = {
                                            selectedCategory = category
                                            isCategoryDropdownExpanded = false
                                        }
                                    )
                                }
                            }
                        }
                    }

                    if (selectedYear.isNotEmpty() || selectedCategory.isNotEmpty()) {
                        TextButton(
                            onClick = {
                                selectedYear = ""
                                selectedCategory = ""
                            },
                            modifier = Modifier.align(Alignment.End)
                        ) {
                            Text("Сбросить фильтры")
                        }
                    }
                }
            }

            Box(
                modifier = Modifier.fillMaxSize().padding(horizontal = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                when (state) {
                    is PhotoListState.Loading -> {
                        CircularProgressIndicator()
                    }

                    is PhotoListState.Error -> {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Text(
                                text = (state as PhotoListState.Error).message,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }

                    is PhotoListState.Success -> {
                        if (filteredPhotos.isEmpty()) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = "Нет премий",
                                    style = MaterialTheme.typography.titleMedium
                                )
                            }
                        } else {
                            LazyVerticalGrid(
                                columns = GridCells.Fixed(2),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                                contentPadding = PaddingValues(8.dp)
                            ) {
                                items(
                                    count = filteredPhotos.size,
                                    key = { index -> filteredPhotos[index].id }
                                ) { index ->
                                    PhotoGridItem(
                                        photo = filteredPhotos[index],
                                        onClick = {
                                            navController.navigate("photo_detail/${filteredPhotos[index].id}")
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
}