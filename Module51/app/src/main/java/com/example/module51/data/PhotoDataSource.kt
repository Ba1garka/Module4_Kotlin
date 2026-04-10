package com.example.module51.data

import android.content.ContentValues
import android.content.Context
import android.graphics.Bitmap
import android.os.Environment
import android.provider.MediaStore
import com.example.module51.App
import com.example.module51.domain.photo.PhotoEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class PhotoDataSource {
    private val context: Context = App.context

    // приватная папка
    private val picturesDir: File = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES) ?: context.filesDir


    suspend fun getAllPhotos(): List<PhotoEntity> = withContext(Dispatchers.IO) {
        val files = picturesDir.listFiles { file ->
            file.isFile && file.extension.lowercase() in listOf("jpg", "jpeg", "png")
        } ?: emptyArray()

        files.map { file ->
            PhotoEntity(
                file = file,
                name = file.name,
                path = file.absolutePath,
                timestamp = file.lastModified()
            )
        }.sortedByDescending { it.timestamp }
    }

    // сохр в прив папку
    suspend fun savePhoto(bitmap: Bitmap): PhotoEntity = withContext(Dispatchers.IO) {
        val timestamp = System.currentTimeMillis()
        val fileName = generateFileName(timestamp)
        val file = File(picturesDir, fileName)

        file.outputStream().use { output ->
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, output)
        }

        PhotoEntity(
            file = file,
            name = fileName,
            path = file.absolutePath,
            timestamp = timestamp
        )
    }

    suspend fun deletePhoto(photo: PhotoEntity): Boolean = withContext(Dispatchers.IO) {
        return@withContext photo.file.delete()
    }

    suspend fun exportToGallery(photo: PhotoEntity): Boolean = withContext(Dispatchers.IO) {
        return@withContext try {
            val sourceFile = photo.file
            val displayName = "Exported_${photo.name}"

            val contentValues = ContentValues().apply {
                put(MediaStore.Images.Media.DISPLAY_NAME, displayName)
                put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
                put(MediaStore.Images.Media.RELATIVE_PATH, Environment.DIRECTORY_PICTURES + "/MyAppImported")
                put(MediaStore.Images.Media.IS_PENDING, 1)
            }

            val uri = context.contentResolver.insert(
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                contentValues
            ) ?: return@withContext false

            context.contentResolver.openOutputStream(uri).use { output ->
                sourceFile.inputStream().use { input ->
                    input.copyTo(output!!)
                }
            }

            contentValues.clear()
            contentValues.put(MediaStore.Images.Media.IS_PENDING, 0)
            context.contentResolver.update(uri, contentValues, null, null)

            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    private fun generateFileName(timestamp: Long): String {
        val dateFormat = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault())
        val dateString = dateFormat.format(Date(timestamp))
        return "IMG_${dateString}.jpg"
    }
}