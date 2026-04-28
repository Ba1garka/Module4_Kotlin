package com.example.data.repository

import com.example.domain.model.User
import com.example.domain.repository.UserRepository
import com.example.plugins.Users
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.select
import org.jetbrains.exposed.sql.transactions.transaction
import org.mindrot.jbcrypt.BCrypt

class UserRepositoryImpl : UserRepository {

    override suspend fun findByUsername(username: String): User? = transaction {
        Users.select { Users.username eq username }
            .map { row ->
                User(
                    id = row[Users.id],
                    username = row[Users.username],
                    passwordHash = row[Users.passwordHash],
                    role = row[Users.role]
                )
            }
            .singleOrNull()
    }

    override suspend fun createUser(username: String, passwordHash: String): User = transaction {
        val userId = Users.insert {
            it[this.username] = username
            it[this.passwordHash] = passwordHash
        } get Users.id

        User(
            id = userId,
            username = username,
            passwordHash = passwordHash,
            role = "user"
        )
    }

    override suspend fun getUserProfile(userId: Int): User? = transaction {
        Users.select { Users.id eq userId }
            .map { row ->
                User(
                    id = row[Users.id],
                    username = row[Users.username],
                    passwordHash = row[Users.passwordHash],
                    role = row[Users.role]
                )
            }
            .singleOrNull()
    }

    override suspend fun validateCredentials(username: String, password: String): User? {
        val user = findByUsername(username)
        return if (user != null && BCrypt.checkpw(password, user.passwordHash)) user else null
    }
}