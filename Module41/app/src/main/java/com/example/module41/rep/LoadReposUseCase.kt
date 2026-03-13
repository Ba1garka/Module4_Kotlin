package com.example.module41.rep

class LoadReposUseCase(
    private val repository: RepoRepository
) {
    suspend operator fun invoke(): Result<List<RepositoryDTO>> {
        return try {
            Result.success(repository.getRepoFromFile())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}