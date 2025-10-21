package com.conference.service.controller

import com.conference.service.dto.ConferenceRequest
import com.conference.service.dto.ConferenceResponse
import com.conference.service.service.ConferenceService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.servlet.http.HttpServletRequest
import org.springframework.http.HttpStatus
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import org.springframework.web.multipart.MultipartFile

@RestController
@RequestMapping("/api/conferences")
@Tag(name = "Conferences", description = "Conference Management API")
class ConferenceController(private val conferenceService: ConferenceService) {

    @PostMapping
    @Operation(summary = "Create a new conference", description = "Creates a new conference (requires ORGANIZER capability)")
    fun createConference(
        @RequestBody request: ConferenceRequest,
        servletRequest: HttpServletRequest
    ): ResponseEntity<ConferenceResponse> {
        val username = servletRequest.getAttribute("username") as? String
            ?: return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()

        val capabilities = servletRequest.getAttribute("capabilities") as? List<*>
            ?: return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()

        if ("conference:create" !in capabilities.map { it.toString() }) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build()
        }

        return try {
            val response = conferenceService.createConference(request, username)
            ResponseEntity.status(HttpStatus.CREATED).body(response)
        } catch (e: IllegalArgumentException) {
            ResponseEntity.badRequest().build()
        }
    }

    @GetMapping
    @Operation(summary = "Get all conferences", description = "Retrieves all conferences")
    fun getAllConferences(): ResponseEntity<List<ConferenceResponse>> {
        val conferences = conferenceService.getAllConferences()
        return ResponseEntity.ok(conferences)
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get conference by ID", description = "Retrieves a specific conference by ID")
    fun getConferenceById(@PathVariable id: Long): ResponseEntity<ConferenceResponse> {
        return try {
            val conference = conferenceService.getConferenceById(id)
            ResponseEntity.ok(conference)
        } catch (e: IllegalArgumentException) {
            ResponseEntity.notFound().build()
        }
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get conferences by status", description = "Retrieves conferences filtered by status")
    fun getConferencesByStatus(@PathVariable status: String): ResponseEntity<List<ConferenceResponse>> {
        val conferences = conferenceService.getConferencesByStatus(status)
        return ResponseEntity.ok(conferences)
    }

    @GetMapping("/my")
    @Operation(summary = "Get my conferences", description = "Retrieves conferences organized by current user")
    fun getMyConferences(servletRequest: HttpServletRequest): ResponseEntity<List<ConferenceResponse>> {
        val username = servletRequest.getAttribute("username") as? String
            ?: return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()

        val conferences = conferenceService.getConferencesByOrganizer(username)
        return ResponseEntity.ok(conferences)
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update conference", description = "Updates an existing conference (organizer only)")
    fun updateConference(
        @PathVariable id: Long,
        @RequestBody request: ConferenceRequest,
        servletRequest: HttpServletRequest
    ): ResponseEntity<ConferenceResponse> {
        val username = servletRequest.getAttribute("username") as? String
            ?: return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()

        val capabilities = servletRequest.getAttribute("capabilities") as? List<*>
            ?: return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()

        if ("conference:update" !in capabilities.map { it.toString() }) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build()
        }

        return try {
            val response = conferenceService.updateConference(id, request, username)
            ResponseEntity.ok(response)
        } catch (e: IllegalArgumentException) {
            ResponseEntity.badRequest().build()
        }
    }

    @PostMapping("/{id}/logo")
    @Operation(summary = "Upload conference logo", description = "Uploads a logo image for the conference (organizer only)")
    fun uploadLogo(
        @PathVariable id: Long,
        @RequestParam("file") file: MultipartFile,
        servletRequest: HttpServletRequest
    ): ResponseEntity<ConferenceResponse> {
        val username = servletRequest.getAttribute("username") as? String
            ?: return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()

        return try {
            val response = conferenceService.uploadLogo(id, file, username)
            ResponseEntity.ok(response)
        } catch (e: IllegalArgumentException) {
            ResponseEntity.badRequest().build()
        }
    }

    @GetMapping("/{id}/logo")
    @Operation(summary = "Get conference logo", description = "Retrieves the logo image for a conference")
    fun getLogo(@PathVariable id: Long): ResponseEntity<ByteArray> {
        return try {
            val (logo, type) = conferenceService.getLogo(id)
            ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(type))
                .body(logo)
        } catch (e: IllegalArgumentException) {
            ResponseEntity.notFound().build()
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete conference", description = "Deletes a conference (organizer only)")
    fun deleteConference(
        @PathVariable id: Long,
        servletRequest: HttpServletRequest
    ): ResponseEntity<Void> {
        val username = servletRequest.getAttribute("username") as? String
            ?: return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()

        val capabilities = servletRequest.getAttribute("capabilities") as? List<*>
            ?: return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()

        if ("conference:delete" !in capabilities.map { it.toString() }) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build()
        }

        return try {
            conferenceService.deleteConference(id, username)
            ResponseEntity.noContent().build()
        } catch (e: IllegalArgumentException) {
            ResponseEntity.badRequest().build()
        }
    }
}
