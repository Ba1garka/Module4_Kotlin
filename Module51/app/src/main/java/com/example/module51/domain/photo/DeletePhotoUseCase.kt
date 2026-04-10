package com.example.module51.domain.photo

import com.example.module51.data.PhotoRepository
import com.example.module51.domain.photo.PhotoEntity

class DeletePhotoUseCase(
    private val photoRepository: PhotoRepository
) {
    suspend operator fun invoke(photo: PhotoEntity): Result<Boolean> {
        return runCatching {
            photoRepository.deletePhoto(photo)
        }
    }
}