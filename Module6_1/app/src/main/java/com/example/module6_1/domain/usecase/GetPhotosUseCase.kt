package com.example.module6_1.domain.usecase

import com.example.module6_1.domain.model.PhotoEntity
import com.example.module6_1.domain.repository.PhotoRepository

class GetPhotosUseCase(
    private val repository: PhotoRepository
) {
    suspend operator fun invoke(limit: Int = 20): Result<List<PhotoEntity>> {
        return repository.getPhotos(limit)
    }
}