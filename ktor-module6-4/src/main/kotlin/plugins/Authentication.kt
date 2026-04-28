package com.example.plugins

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*
import com.example.security.JwtConfig

fun Application.configureAuthentication() {

    val algorithm = Algorithm.HMAC256(JwtConfig.SECRET)
    val verifier = JWT.require(algorithm).build()

    install(Authentication) {
        jwt("auth-jwt") {
            verifier(verifier)
            validate { credential ->
                val username = credential.payload.getClaim("username").asString()
                if (username != null) {
                    JWTPrincipal(credential.payload)
                } else null
            }
        }
    }
}
