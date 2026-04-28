package com.example.module6_3.data.source


import com.example.module6_3.Network
import com.example.module6_3.data.model.UserDto
import com.example.module6_3.data.model.UsersDto
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.url
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class UserDataSource {

    suspend fun getUsers(token: String): Result<UsersDto> = withContext(Dispatchers.IO){
        runCatching {
            val result = Network.client.get {
                url("${Network.BASE_URL}users?limit=10")
                header("Authorization", "Bearer $token")
            }
            result.body<UsersDto>()
        }
    }

    suspend fun getUserById(token: String, userId: Int): Result<UserDto> = withContext(Dispatchers.IO) {
        runCatching {
            val result = Network.client.get {
                url("${Network.BASE_URL}users/$userId")
                header("Authorization", "Bearer $token")
            }
            result.body()
        }
    }
}