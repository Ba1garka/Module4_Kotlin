package com.example.module51.domain.photo


import com.example.module51.data.PhotoRepository

class ExportPhotoUseCase(
    private val photoRepository: PhotoRepository
) {
    suspend fun invoke(photo: PhotoEntity): Result<Boolean> {
        return runCatching {
            photoRepository.exportToGallery(photo)
        }
    }
}