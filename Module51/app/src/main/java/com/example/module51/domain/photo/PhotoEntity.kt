package com.example.module51.domain.photo

import android.text.format.DateFormat
import java.io.File

data class PhotoEntity(
    val file: File,
    val name: String,
    val path: String,
    val timestamp: Long
)