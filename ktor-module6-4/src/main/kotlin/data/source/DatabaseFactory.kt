package com.example.data.source


import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import org.jetbrains.exposed.sql.Database

object DatabaseFactory {
    private const val HOST = "ep-empty-bonus-an1gbuzc.c-6.us-east-1.aws.neon.tech"
    private const val PORT = 5432
    private const val DATABASE = "neondb"
    private const val USER = "neondb_owner"
    private const val PASSWORD = "npg_o5AzF0JCNUMc"

    private const val JDBC_URL = "jdbc:postgresql://$HOST:$PORT/$DATABASE?sslmode=require&user=$USER&password=$PASSWORD"

    fun init() {
        val config = HikariConfig().apply {
            jdbcUrl = JDBC_URL
            driverClassName = "org.postgresql.Driver"
            maximumPoolSize = 10
            isAutoCommit = false
        }
        Database.connect(HikariDataSource(config))
    }
}