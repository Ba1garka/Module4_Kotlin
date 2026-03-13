package com.example.module41.rep

sealed class RepoSearchState {
    object Loading : RepoSearchState()
    data class Content(
        val repos: List<RepositoryDTO>,
        val query: String = ""
    ) : RepoSearchState()
    data class Error(val message: String) : RepoSearchState()
    object Empty : RepoSearchState()
}