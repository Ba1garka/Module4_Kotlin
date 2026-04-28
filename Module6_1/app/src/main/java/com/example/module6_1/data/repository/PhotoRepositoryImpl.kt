package com.example.module6_1.data.repository


import com.example.module6_1.data.source.PhotoDataSource
import com.example.module6_1.domain.model.PhotoEntity
import com.example.module6_1.domain.repository.PhotoRepository

class PhotoRepositoryImpl(
    private val photoDataSource: PhotoDataSource
) : PhotoRepository {

    override suspend fun getPhotos(limit: Int): Result<List<PhotoEntity>> {
        return try {
            val photos = photoDataSource.getPhotos(limit)
            Result.success(photos.map { dto ->
                PhotoEntity(
                    id= dto.id.toString() ,
                    author = dto.author,
//                    width = dto.width,
//                    height = dto.height,
                    imageUrl = "https://placebear.com/${800 + dto.id}/600",
                    thumbnailUrl = "https://placebear.com/${800 + dto.id}/300"
                )
            })
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}