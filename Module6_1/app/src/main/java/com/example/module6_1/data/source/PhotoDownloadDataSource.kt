package com.example.module6_1.data.source

import android.content.Context
import android.net.Uri
import com.example.module6_1.App
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.net.URL


class PhotoDownloadDataSource {
    suspend fun downloadToTempFile(
        imageUrl: String,
        fileName: String
    ): Result<File> = withContext(Dispatchers.IO) {
        try {
            val tempFile = File(App.context.cacheDir, fileName)
            URL(imageUrl).openStream().use { input ->
                tempFile.outputStream().use { output ->
                    input.copyTo(output)
                }
            }
            Result.success(tempFile)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun saveToSelectedUri(tempFile: File, targetUri: Uri): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            App.context.contentResolver.openOutputStream(targetUri)?.use { output ->
                tempFile.inputStream().use { input ->
                    input.copyTo(output)
                }
            }
            tempFile.delete()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}