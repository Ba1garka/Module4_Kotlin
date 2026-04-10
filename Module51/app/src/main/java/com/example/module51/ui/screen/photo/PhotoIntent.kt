package com.example.module51.ui.screen.photo

import android.graphics.Bitmap
import com.example.module51.domain.photo.PhotoEntity

sealed interface PhotoIntent {
    data object Load : PhotoIntent
    data class TakePhoto(val bitmap: Bitmap) : PhotoIntent
    data class DeletePhoto(val photo: PhotoEntity) : PhotoIntent

    data class ExportPhoto(val photo: PhotoEntity) : PhotoIntent
}