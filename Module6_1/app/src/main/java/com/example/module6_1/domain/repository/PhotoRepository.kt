package com.example.module6_1.domain.repository

import com.example.module6_1.domain.model.PhotoEntity

interface PhotoRepository {

    suspend fun getPhotos(limit: Int = 20) : Result<List<PhotoEntity>>
}