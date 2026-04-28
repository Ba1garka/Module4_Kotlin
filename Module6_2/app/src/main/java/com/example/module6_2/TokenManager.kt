package com.example.module6_2

object TokenManager {
    private var token: String? = null

    fun saveToken(token: String) {
        this.token = token
    }

    fun getToken(): String? = token

}