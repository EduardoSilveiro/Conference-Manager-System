package com.conference.auth.config

import com.conference.auth.model.User
import com.conference.auth.repository.UserRepository
import org.springframework.boot.CommandLineRunner
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.crypto.password.PasswordEncoder

@Configuration
class DataLoader {

    @Bean
    fun loadData(userRepository: UserRepository, passwordEncoder: PasswordEncoder) = CommandLineRunner {
        // Admin user
        val admin = User(
            username = "admin",
            password = passwordEncoder.encode("admin123"),
            email = "admin@conference.com",
            roles = mutableSetOf("ADMIN", "ORGANIZER", "REVIEWER", "AUTHOR", "USER")
        )

        // Organizer user
        val organizer = User(
            username = "organizer",
            password = passwordEncoder.encode("organizer123"),
            email = "organizer@conference.com",
            roles = mutableSetOf("ORGANIZER", "AUTHOR", "USER")
        )

        // Reviewer user
        val reviewer = User(
            username = "reviewer",
            password = passwordEncoder.encode("reviewer123"),
            email = "reviewer@conference.com",
            roles = mutableSetOf("REVIEWER", "AUTHOR", "USER")
        )

        // Author user
        val author = User(
            username = "author",
            password = passwordEncoder.encode("author123"),
            email = "author@conference.com",
            roles = mutableSetOf("AUTHOR", "USER")
        )

        // Regular user
        val user = User(
            username = "user",
            password = passwordEncoder.encode("user123"),
            email = "user@conference.com",
            roles = mutableSetOf("USER")
        )

        // Generate capabilities for each user
        val users = listOf(admin, organizer, reviewer, author, user)
        users.forEach { u ->
            val capabilities = generateCapabilitiesFromRoles(u.roles)
            userRepository.save(u.copy(capabilities = capabilities.toMutableSet()))
        }

        println("=== Sample Users Loaded ===")
        println("Admin: admin / admin123")
        println("Organizer: organizer / organizer123")
        println("Reviewer: reviewer / reviewer123")
        println("Author: author / author123")
        println("User: user / user123")
        println("==========================")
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
