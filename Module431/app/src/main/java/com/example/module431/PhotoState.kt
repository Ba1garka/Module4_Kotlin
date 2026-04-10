package com.example.module43

data class PhotoState(
    val isProcessing: Boolean = false,
    val statusMessage: String = "Запустите обработку",
    val progress: Int = 0,
    val resultMessage: String = "",
    val errorMessage: String = "",
    val isCompleted: Boolean = false
)