package com.example.module41.rep

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow

class SearchReposUseCase(
    private val repository: RepoRepository
) {
    operator fun invoke(query: String): Flow<Result<List<RepositoryDTO>>> = flow {
        emit(Result.success(emptyList()))

        if (query.isBlank()) {
            emit(Result.success(emptyList()))
            return@flow
        }

        // Эмуляция задержки поиска
        delay(500)

        val allRepos = repository.getRepoFromFile()
        val results = allRepos.filter { repo ->
            repo.full_name.contains(query, ignoreCase = true) ||
                    (repo.description?.contains(query, ignoreCase = true) == true) ||
                    (repo.language?.contains(query, ignoreCase = true) == true)
        }

        emit(Result.success(results))
    }.catch { e ->
        emit(Result.failure(e))
    }
}

