package com.example.module51.domain.photo

import com.example.module51.data.PhotoRepository
import com.example.module51.domain.photo.PhotoEntity

class GetPhotosUseCase(
    private val photoRepository: PhotoRepository
) {
    suspend operator fun invoke(): Result<List<PhotoEntity>> {
        return runCatching {
            photoRepository.getAllPhotos()
        }
    }
}