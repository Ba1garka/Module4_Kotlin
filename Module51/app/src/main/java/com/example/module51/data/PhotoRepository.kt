package com.example.module51.data


import com.example.module51.domain.photo.PhotoEntity

class PhotoRepository(
    private val photoDataSource: PhotoDataSource
) {
    suspend fun getAllPhotos(): List<PhotoEntity> {
        return photoDataSource.getAllPhotos()
    }

    suspend fun savePhoto(bitmap: android.graphics.Bitmap): PhotoEntity {
        return photoDataSource.savePhoto(bitmap)
    }

    suspend fun deletePhoto(photo: PhotoEntity): Boolean {
        return photoDataSource.deletePhoto(photo)
    }

    suspend fun exportToGallery(photo: PhotoEntity): Boolean {
        return photoDataSource.exportToGallery(photo)
    }
}