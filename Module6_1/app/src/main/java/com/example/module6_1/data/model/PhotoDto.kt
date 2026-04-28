package com.example.module6_1.data.model

import com.google.gson.annotations.SerializedName

data class PhotoDto(
    @SerializedName("id")
    val id: Int,

    @SerializedName("title")
    val author: String,

//    @SerializedName("width")
//    val width: Int,
//
//    @SerializedName("height")
//    val height: Int,

    @SerializedName("url")
    val imageUrl: String,

    @SerializedName("thumbnailUrl")
    val thumbnailUrl: String,
)