package com.conference.service.service

import com.conference.service.dto.ConferenceRequest
import com.conference.service.dto.ConferenceResponse
import com.conference.service.model.Conference
import com.conference.service.repository.ConferenceRepository
import org.springframework.stereotype.Service
import org.springframework.web.multipart.MultipartFile
import java.time.LocalDateTime

@Service
class ConferenceService(private val conferenceRepository: ConferenceRepository) {

    fun createConference(request: ConferenceRequest, username: String): ConferenceResponse {
        val conference = Conference(
            name = request.name,
            description = request.description,
            startDate = request.startDate,
            endDate = request.endDate,
            location = request.location,
            website = request.website,
            organizerUsername = username,
            status = request.status
        )

        val saved = conferenceRepository.save(conference)
        return mapToResponse(saved)
    }

    fun getAllConferences(): List<ConferenceResponse> {
        return conferenceRepository.findAll().map { mapToResponse(it) }
    }

    fun getConferenceById(id: Long): ConferenceResponse {
        val conference = conferenceRepository.findById(id)
            .orElseThrow { IllegalArgumentException("Conference not found") }
        return mapToResponse(conference)
    }

    fun getConferencesByStatus(status: String): List<ConferenceResponse> {
        return conferenceRepository.findByStatus(status).map { mapToResponse(it) }
    }

    fun getConferencesByOrganizer(username: String): List<ConferenceResponse> {
        return conferenceRepository.findByOrganizerUsername(username).map { mapToResponse(it) }
    }

    fun updateConference(id: Long, request: ConferenceRequest, username: String): ConferenceResponse {
        val conference = conferenceRepository.findById(id)
            .orElseThrow { IllegalArgumentException("Conference not found") }

        // Check if user is the organizer
        if (conference.organizerUsername != username) {
            throw IllegalArgumentException("Only organizer can update conference")
        }

        val updated = conference.copy(
            name = request.name,
            description = request.description,
            startDate = request.startDate,
            endDate = request.endDate,
            location = request.location,
            website = request.website,
            status = request.status,
            updatedAt = LocalDateTime.now()
        )

        val saved = conferenceRepository.save(updated)
        return mapToResponse(saved)
    }

    fun uploadLogo(id: Long, file: MultipartFile, username: String): ConferenceResponse {
        val conference = conferenceRepository.findById(id)
            .orElseThrow { IllegalArgumentException("Conference not found") }

        if (conference.organizerUsername != username) {
            throw IllegalArgumentException("Only organizer can upload logo")
        }

        val updated = conference.copy(
            logoImage = file.bytes,
            logoImageType = file.contentType,
            updatedAt = LocalDateTime.now()
        )

        val saved = conferenceRepository.save(updated)
        return mapToResponse(saved)
    }

    fun getLogo(id: Long): Pair<ByteArray, String> {
        val conference = conferenceRepository.findById(id)
            .orElseThrow { IllegalArgumentException("Conference not found") }

        val logo = conference.logoImage ?: throw IllegalArgumentException("No logo found")
        val type = conference.logoImageType ?: "image/jpeg"

        return Pair(logo, type)
    }

    fun deleteConference(id: Long, username: String) {
        val conference = conferenceRepository.findById(id)
            .orElseThrow { IllegalArgumentException("Conference not found") }

        if (conference.organizerUsername != username) {
            throw IllegalArgumentException("Only organizer can delete conference")
        }

        conferenceRepository.delete(conference)
    }

    private fun mapToResponse(conference: Conference): ConferenceResponse {
        return ConferenceResponse(
            id = conference.id!!,
            name = conference.name,
            description = conference.description,
            startDate = conference.startDate,
            endDate = conference.endDate,
            location = conference.location,
            website = conference.website,
            organizerUsername = conference.organizerUsername,
            hasLogo = conference.logoImage != null,
            logoImageType = conference.logoImageType,
            status = conference.status,
            createdAt = conference.createdAt,
            updatedAt = conference.updatedAt
        )
    }
}
