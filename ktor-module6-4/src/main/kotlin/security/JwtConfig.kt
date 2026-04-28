package com.example.security

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import java.util.Date

object JwtConfig {
    const val SECRET = "my-very-secret-key-for-nobel-prize-api-2024-32chars"
    private const val ISSUER = "nobel-prize-server"
    private const val TOKEN_EXPIRY_MINUTES = 30L

    private val algorithm = Algorithm.HMAC256(SECRET)
    val verifier = JWT.require(algorithm).withIssuer(ISSUER).build()

    fun generateToken(userId: Int, username: String, role: String): String {
        return JWT.create()
            .withIssuer(ISSUER)
            .withClaim("userId", userId)
            .withClaim("username", username)
            .withClaim("role", role)
            .withIssuedAt(Date())
            .withExpiresAt(Date(System.currentTimeMillis() + TOKEN_EXPIRY_MINUTES * 60 * 1000))
            .sign(algorithm)
    }
}