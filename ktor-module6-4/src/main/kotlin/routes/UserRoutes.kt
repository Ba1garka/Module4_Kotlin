package com.example.routes


import com.example.di.AppModule
import io.ktor.http.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.userRoutes() {
    authenticate("auth-jwt") {
        route("/users/me") {
            get {
                val userId = call.principal<JWTPrincipal>()?.payload?.getClaim("userId")?.asInt()
                    ?: return@get
                val profile = AppModule.userController.getProfile(userId)
                if (profile != null) call.respond(profile)
                else call.respond(HttpStatusCode.NotFound, mapOf("error" to "User not found"))
            }

            route("/prizes") {
                get {
                    val userId = call.principal<JWTPrincipal>()?.payload?.getClaim("userId")?.asInt()
                        ?: return@get
                    call.respond(AppModule.userController.getFavorites(userId))
                }

                post("/{prizeId}") {
                    val userId = call.principal<JWTPrincipal>()?.payload?.getClaim("userId")?.asInt()
                        ?: return@post
                    val prizeId = call.parameters["prizeId"] ?: return@post
                    if (AppModule.userController.addFavorite(userId, prizeId)) {
                        call.respond(HttpStatusCode.Created, mapOf("message" to "Added to favorites"))
                    } else {
                        call.respond(HttpStatusCode.Conflict, mapOf("error" to "Already in favorites"))
                    }
                }

                delete("/{prizeId}") {
                    val userId = call.principal<JWTPrincipal>()?.payload?.getClaim("userId")?.asInt()
                        ?: return@delete
                    val prizeId = call.parameters["prizeId"] ?: return@delete
                    if (AppModule.userController.removeFavorite(userId, prizeId)) {
                        call.respond(mapOf("message" to "Removed from favorites"))
                    } else {
                        call.respond(HttpStatusCode.NotFound, mapOf("error" to "Not in favorites"))
                    }
                }
            }
        }
    }
}