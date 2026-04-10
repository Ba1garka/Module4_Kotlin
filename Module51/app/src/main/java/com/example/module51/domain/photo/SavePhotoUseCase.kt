package com.example.module51.domain.photo

import android.graphics.Bitmap
import com.example.module51.data.PhotoRepository
import com.example.module51.domain.photo.PhotoEntity

class SavePhotoUseCase(
    private val photoRepository: PhotoRepository
) {
    suspend operator fun invoke(bitmap: Bitmap): Result<PhotoEntity> {
        return runCatching {
            photoRepository.savePhoto(bitmap)
        }
    }
}