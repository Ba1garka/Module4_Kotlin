package com.example.module41.rep


import com.example.module41.App
import com.example.module41.R
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import java.io.IOException

class RepoRepository() {

    private var allRepos: List<RepositoryDTO> = emptyList()

    suspend fun getRepoFromFile(): List<RepositoryDTO> = withContext(Dispatchers.IO) {
        if (allRepos.isNotEmpty()) return@withContext allRepos

        try {

            val jsonString = App.context.resources.openRawResource(R.raw.github_repos)
                .bufferedReader()
                .use { it.readText() }

            allRepos = Json.decodeFromString(jsonString)
            allRepos
        } catch (e: IOException) {
            e.printStackTrace()
            emptyList()
        }
    }

}