package com.example.module6_3.data.repository

import com.example.module6_3.data.source.UserDataSource
import com.example.module6_3.domain.model.UserEntity
import com.example.module6_3.domain.repository.UserRepository


class UserRepositoryImpl(
    private val userDataSource: UserDataSource
) : UserRepository {

    override suspend fun getUsers(token: String): Result<List<UserEntity>> {
        return userDataSource.getUsers(token).map { list ->
            list.users.map { dto ->
                UserEntity(
                    id = dto.id,
                    username = dto.username,
                    email = dto.email,
                    firstName = dto.firstName,
                    lastName = dto.lastName,
                    gender = dto.gender,
                    image = dto.image,
                    token = null
                )
            }
        }
    }

    override suspend fun getUserById(token: String, userId: Int): Result<UserEntity> {
        return userDataSource.getUserById(token, userId).map { dto ->
            UserEntity(
                id = dto.id,
                username = dto.username,
                email = dto.email,
                firstName = dto.firstName,
                lastName = dto.lastName,
                gender = dto.gender,
                image = dto.image,
                token = null
            )
        }
    }
}