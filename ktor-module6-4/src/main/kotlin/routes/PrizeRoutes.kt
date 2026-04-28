package com.example.routes

import com.example.di.AppModule
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.prizeRoutes() {
    authenticate("auth-jwt") {
        route("/prizes") {
            get {
                val prizes = AppModule.prizeController.getAllPrizes()
                call.respond(prizes)
            }

            get("/{year}/{category}") {
                val year = call.parameters["year"]
                val category = call.parameters["category"]

                if (year == null || category == null) {
                    call.respond(HttpStatusCode.BadRequest, mapOf("error" to "Year and category are required"))
                    return@get
                }

                val prize = AppModule.prizeController.getPrizeByYearAndCategory(year, category)

                if (prize != null) {
                    call.respond(prize)
                } else {
                    call.respond(HttpStatusCode.NotFound, mapOf("error" to "Prize not found for year $year and category $category"))
                }
            }

            get("/{year}/{category}/laureates") {
                val year = call.parameters["year"]
                val category = call.parameters["category"]

                if (year == null || category == null) {
                    call.respond(HttpStatusCode.BadRequest, mapOf("error" to "Year and category are required"))
                    return@get
                }

                val laureates = AppModule.prizeController.getLaureatesByPrize(year, category)

                if (laureates != null) {
                    call.respond(laureates)
                } else {
                    call.respond(HttpStatusCode.NotFound, mapOf("error" to "Prize not found for year $year and category $category"))
                }
            }
        }
    }
}