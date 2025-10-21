package com.conference.service.config

import com.conference.service.model.Conference
import com.conference.service.repository.ConferenceRepository
import org.springframework.boot.CommandLineRunner
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import java.time.LocalDate

@Configuration
class DataLoader {

    @Bean
    fun loadData(conferenceRepository: ConferenceRepository) = CommandLineRunner {
        // Sample conferences
        val conference1 = Conference(
            name = "International Conference on Software Engineering 2025",
            description = "Premier conference for software engineering research and practice",
            startDate = LocalDate.of(2025, 6, 15),
            endDate = LocalDate.of(2025, 6, 18),
            location = "Lisbon, Portugal",
            website = "https://icse2025.example.com",
            organizerUsername = "organizer",
            status = "PUBLISHED"
        )

        val conference2 = Conference(
            name = "AI and Machine Learning Summit 2025",
            description = "Exploring the latest advances in artificial intelligence",
            startDate = LocalDate.of(2025, 9, 10),
            endDate = LocalDate.of(2025, 9, 13),
            location = "San Francisco, USA",
            website = "https://aiml2025.example.com",
            organizerUsername = "admin",
            status = "PUBLISHED"
        )

        val conference3 = Conference(
            name = "Web Technologies Conference 2025",
            description = "Conference on modern web development and technologies",
            startDate = LocalDate.of(2025, 11, 5),
            endDate = LocalDate.of(2025, 11, 8),
            location = "Barcelona, Spain",
            website = "https://webtech2025.example.com",
            organizerUsername = "organizer",
            status = "DRAFT"
        )

        conferenceRepository.saveAll(listOf(conference1, conference2, conference3))

        println("=== Sample Conferences Loaded ===")
        println("3 conferences created")
        println("=================================")
    }
}
