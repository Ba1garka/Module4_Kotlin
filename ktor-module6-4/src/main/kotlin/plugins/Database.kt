package com.example.plugins



import com.example.data.source.DatabaseFactory
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.javatime.datetime
import org.jetbrains.exposed.sql.transactions.transaction

object Users : org.jetbrains.exposed.sql.Table("users") {
    val id = integer("id").autoIncrement()
    val username = varchar("username", 100).uniqueIndex()
    val passwordHash = varchar("password_hash", 255)
    val role = varchar("role", 50).default("user")
    override val primaryKey = PrimaryKey(id)
}

object Prizes : org.jetbrains.exposed.sql.Table("prizes") {
    val id = varchar("id", 50)
    val awardYear = varchar("award_year", 10)
    val category = varchar("category", 50)
    val fullName = varchar("full_name", 255)
    val motivation = text("motivation")
    val detailLink = varchar("detail_link", 500).nullable()
    override val primaryKey = PrimaryKey(id)
}

object Laureates : org.jetbrains.exposed.sql.Table("laureates") {
    val id = varchar("id", 50)
    val prizeId = varchar("prize_id", 50).references(Prizes.id)
    val fullName = varchar("full_name", 255)
    val portion = varchar("portion", 50).nullable()
    val motivation = text("motivation")
    val portraitUrl = varchar("portrait_url", 500).nullable()
    override val primaryKey = PrimaryKey(id)
}

object UserPrizes : org.jetbrains.exposed.sql.Table("user_prizes") {
    val userId = integer("user_id").references(Users.id)
    val prizeId = varchar("prize_id", 50).references(Prizes.id)
    val addedAt = datetime("added_at")
    override val primaryKey = PrimaryKey(userId, prizeId)
}

suspend fun initializeDatabase() {
    DatabaseFactory.init()
    transaction {
        SchemaUtils.createMissingTablesAndColumns(Users, Prizes, Laureates, UserPrizes)
    }
}