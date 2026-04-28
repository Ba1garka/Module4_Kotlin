package com.example.module6_1.data.source


import com.example.module6_1.data.model.PhotoDto
import retrofit2.http.GET
import retrofit2.http.Query

interface PhotoDataSource {

    @GET("photos")
    suspend fun getPhotos(
        @Query("_limit") limit: Int = 20
    ): List<PhotoDto>

}