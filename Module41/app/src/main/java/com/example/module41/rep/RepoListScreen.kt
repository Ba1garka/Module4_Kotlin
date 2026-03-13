package com.example.module41.rep

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun RepoListScreen() {
    val repository = remember { RepoRepository() }

    var allRepos by remember { mutableStateOf<List<RepositoryDTO>>(emptyList()) }

    LaunchedEffect(Unit) {
        allRepos = repository.getRepoFromFile()
    }

    var query by remember { mutableStateOf("") }
    var repos by remember { mutableStateOf<List<RepositoryDTO>>(emptyList()) }
    var isLoading by remember { mutableStateOf(false) }


    val scope = rememberCoroutineScope()


    fun <T> debounce(
        waitMs: Long = 500L,
        destinationFunction: (T) -> Unit
    ): (T) -> Unit {
        var debounceJob: Job? = null
        return { param: T ->
            debounceJob?.cancel()
            debounceJob = scope.launch {
                delay(waitMs)
                destinationFunction(param)
            }
        }
    }

    val searchDebounced = remember {
        debounce<String>(waitMs = 500) { searchQuery ->
            scope.launch {
                isLoading = true
                delay(300)
                repos = if (searchQuery.isBlank()) {
                    emptyList()
                } else {
                    withContext(Dispatchers.Default) {
                        allRepos.filter { repo ->
                            repo.full_name.contains(searchQuery, ignoreCase = true) ||
                                    (repo.description?.contains(searchQuery, ignoreCase = true) == true) ||
                                    (repo.language?.contains(searchQuery, ignoreCase = true) == true)
                        }
                    }
                }
                isLoading = false
            }
        }
    }

    fun onQueryChanged(newQuery: String) {
        query = newQuery
        searchDebounced(newQuery)
    }


    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {

        OutlinedTextField(
            value = query,
            onValueChange = ::onQueryChanged,
            label = { Text("Search repositories...") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(8.dp))


        if (isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }


        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(repos) { repo ->
                RepoItem(repo = repo)
            }
        }


        if (!isLoading && query.isNotBlank() && repos.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("No repositories found")
            }
        }
    }
}

@Composable
fun RepoItem(repo: RepositoryDTO) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(12.dp)
        ) {
            Text(
                text = repo.full_name,
                style = MaterialTheme.typography.titleMedium
            )

            if (!repo.description.isNullOrBlank()) {
                Text(
                    text = repo.description,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 2
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                if (!repo.language.isNullOrBlank()) {
                    Text(
                        text = "Language: ${repo.language}",
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Text(
                    text = " ${repo.stargazers_count}",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}