package com.conference.auth.controller

import com.conference.auth.dto.AuthResponse
import com.conference.auth.dto.LoginRequest
import com.conference.auth.dto.RegisterRequest
import com.conference.auth.dto.TokenValidationResponse
import com.conference.auth.service.AuthService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "Authentication and Authorization API with JWT")
class AuthController(private val authService: AuthService) {

    @PostMapping("/register")
    @Operation(summary = "Register a new user", description = "Creates a new user account with specified roles and capabilities")
    fun register(@RequestBody request: RegisterRequest): ResponseEntity<AuthResponse> {
        return try {
            val response = authService.register(request)
            ResponseEntity.ok(response)
        } catch (e: IllegalArgumentException) {
            ResponseEntity.badRequest().build()
        }
    }

    @PostMapping("/login")
    @Operation(summary = "User login", description = "Authenticates user and returns JWT token")
    fun login(@RequestBody request: LoginRequest): ResponseEntity<AuthResponse> {
        return try {
            val response = authService.login(request)
            ResponseEntity.ok(response)
        } catch (e: IllegalArgumentException) {
            ResponseEntity.badRequest().build()
        }
    }

    @PostMapping("/validate")
    @Operation(summary = "Validate JWT token", description = "Validates a JWT token and returns user information")
    fun validateToken(@RequestHeader("Authorization") authHeader: String): ResponseEntity<TokenValidationResponse> {
        val token = authHeader.replace("Bearer ", "")
        val response = authService.validateToken(token)
        return ResponseEntity.ok(response)
    }
}
