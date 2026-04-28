package com.example.module6_3.data.source


import com.example.module6_3.Network
import com.example.module6_3.data.model.LoginDto
import com.example.module6_3.data.model.LoginRequest
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.request.url
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AuthDataSource {

    suspend fun login(username: String, password: String): Result<LoginDto> = withContext(Dispatchers.IO) {
        runCatching {
            val result =  Network.client.post {
                url("${Network.BASE_URL}auth/login")
                contentType(ContentType.Application.Json)
                setBody(LoginRequest(username, password))
            }
            result.body()
        }
    }
}