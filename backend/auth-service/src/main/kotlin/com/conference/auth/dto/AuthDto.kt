package com.conference.auth.dto

data class LoginRequest(
    val username: String,
    val password: String
)

data class RegisterRequest(
    val username: String,
    val password: String,
    val email: String,
    val roles: Set<String> = setOf("USER")
)

data class AuthResponse(
    val token: String,
    val type: String = "Bearer",
    val username: String,
    val email: String,
    val roles: Set<String>,
    val capabilities: Set<String>
)

data class TokenValidationResponse(
    val valid: Boolean,
    val username: String? = null,
    val roles: Set<String>? = null,
    val capabilities: Set<String>? = null
)
