package com.example.module6_2.data.source

import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import com.example.module6_2.Network
import com.example.module6_2.data.model.LoginRequest
import com.example.module6_2.data.model.LoginResponse
import io.ktor.client.request.url

class AuthDataSource {

    suspend fun login(username: String, password: String): Result<LoginResponse> = withContext(Dispatchers.IO) {
        runCatching {
            val response = Network.client.post {
                url("${Network.BASE_URL}auth/login")
                contentType(ContentType.Application.Json)
                setBody(LoginRequest(username, password))
            }

            if (response.status.value == 200) {
                response.body()
            } else {
                throw Exception("Ошибка авторизации: ${response.status.value}")
            }
        }
    }
}
