package com.example

import com.example.di.AppModule
import com.example.plugins.configureAuthentication
import com.example.plugins.configureHTTP
import com.example.plugins.configureMonitoring
import com.example.plugins.configureRouting
import com.example.plugins.configureSerialization
import com.example.plugins.initializeDatabase
import com.example.routes.authRoutes
import com.example.routes.prizeRoutes
import com.example.routes.userRoutes
import io.ktor.server.application.*
import io.ktor.server.plugins.swagger.swaggerUI
import io.ktor.server.routing.routing
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.mindrot.jbcrypt.BCrypt

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

suspend fun Application.module() {

    initializeDatabase()

//    CoroutineScope(Dispatchers.IO).launch {
//        try {
//            AppModule.syncPrizes()
//            println("Синхронизация завершена!")
//        } catch (e: Exception) {
//            println("Ошибка синхронизации: ${e.message}")
//        }
//    }

    configureSerialization()
    configureAuthentication()
    configureHTTP()
    configureMonitoring()
    configureRouting()

    routing {
        authRoutes()
        prizeRoutes()
        userRoutes()

        swaggerUI(path = "swagger", swaggerFile = "openapi.yaml")
    }


    val password = "admin123"
    val hash = BCrypt.hashpw(password, BCrypt.gensalt())
    println("Password: $password")
    println("Hash: $hash")


}
