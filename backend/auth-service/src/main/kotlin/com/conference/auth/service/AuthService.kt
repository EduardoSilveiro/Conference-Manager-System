package com.conference.auth.service

import com.conference.auth.dto.AuthResponse
import com.conference.auth.dto.LoginRequest
import com.conference.auth.dto.RegisterRequest
import com.conference.auth.dto.TokenValidationResponse
import com.conference.auth.model.User
import com.conference.auth.repository.UserRepository
import com.conference.auth.security.JwtTokenProvider
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import java.time.LocalDateTime

@Service
class AuthService(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder,
    private val jwtTokenProvider: JwtTokenProvider
) {

    fun register(request: RegisterRequest): AuthResponse {
        if (userRepository.existsByUsername(request.username)) {
            throw IllegalArgumentException("Username already exists")
        }

        if (userRepository.existsByEmail(request.email)) {
            throw IllegalArgumentException("Email already exists")
        }

        val capabilities = generateCapabilitiesFromRoles(request.roles)

        val user = User(
            username = request.username,
            password = passwordEncoder.encode(request.password),
            email = request.email,
            roles = request.roles.toMutableSet(),
            capabilities = capabilities.toMutableSet()
        )

        val savedUser = userRepository.save(user)
        val token = jwtTokenProvider.generateToken(
            savedUser.username,
            savedUser.roles,
            savedUser.capabilities
        )

        return AuthResponse(
            token = token,
            username = savedUser.username,
            email = savedUser.email,
            roles = savedUser.roles,
            capabilities = savedUser.capabilities
        )
    }

    fun login(request: LoginRequest): AuthResponse {
        val user = userRepository.findByUsername(request.username)
            .orElseThrow { IllegalArgumentException("Invalid username or password") }

        if (!passwordEncoder.matches(request.password, user.password)) {
            throw IllegalArgumentException("Invalid username or password")
        }

        if (!user.enabled) {
            throw IllegalArgumentException("Account is disabled")
        }

        // Update last login
        val updatedUser = user.copy(lastLogin = LocalDateTime.now())
        userRepository.save(updatedUser)

        val token = jwtTokenProvider.generateToken(
            user.username,
            user.roles,
            user.capabilities
        )

        return AuthResponse(
            token = token,
            username = user.username,
            email = user.email,
            roles = user.roles,
            capabilities = user.capabilities
        )
    }

    fun validateToken(token: String): TokenValidationResponse {
        return try {
            val isValid = jwtTokenProvider.validateToken(token)
            if (isValid) {
                val username = jwtTokenProvider.getUsernameFromToken(token)
                val roles = jwtTokenProvider.getRolesFromToken(token)
                val capabilities = jwtTokenProvider.getCapabilitiesFromToken(token)
                
                TokenValidationResponse(
                    valid = true,
                    username = username,
                    roles = roles,
                    capabilities = capabilities
                )
            } else {
                TokenValidationResponse(valid = false)
            }
        } catch (e: Exception) {
            TokenValidationResponse(valid = false)
        }
    }

    private fun generateCapabilitiesFromRoles(roles: Set<String>): Set<String> {
        val capabilities = mutableSetOf<String>()
        
        roles.forEach { role ->
            when (role.uppercase()) {
                "ADMIN" -> {
                    capabilities.addAll(listOf(
                        "conference:create",
                        "conference:read",
                        "conference:update",
                        "conference:delete",
                        "user:manage",
                        "submission:manage"
                    ))
                }
                "ORGANIZER" -> {
                    capabilities.addAll(listOf(
                        "conference:create",
                        "conference:read",
                        "conference:update",
                        "submission:review",
                        "submission:accept"
                    ))
                }
                "REVIEWER" -> {
                    capabilities.addAll(listOf(
                        "conference:read",
                        "submission:review"
                    ))
                }
                "AUTHOR" -> {
                    capabilities.addAll(listOf(
                        "conference:read",
                        "submission:create",
                        "submission:read",
                        "submission:update"
                    ))
                }
                "USER" -> {
                    capabilities.addAll(listOf(
                        "conference:read",
                        "submission:read"
                    ))
                }
            }
        }
        
        return capabilities
    }
}
