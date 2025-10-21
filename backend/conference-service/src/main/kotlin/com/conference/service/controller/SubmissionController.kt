package com.conference.service.controller

import com.conference.service.dto.ReviewRequest
import com.conference.service.dto.SubmissionRequest
import com.conference.service.dto.SubmissionResponse
import com.conference.service.service.SubmissionService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.servlet.http.HttpServletRequest
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpStatus
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import org.springframework.web.multipart.MultipartFile

@RestController
@RequestMapping("/api/submissions")
@Tag(name = "Submissions", description = "Paper Submission Management API")
class SubmissionController(private val submissionService: SubmissionService) {

    @PostMapping
    @Operation(summary = "Create a new submission", description = "Creates a new paper submission (requires AUTHOR capability)")
    fun createSubmission(
        @RequestBody request: SubmissionRequest,
        servletRequest: HttpServletRequest
    ): ResponseEntity<SubmissionResponse> {
        val username = servletRequest.getAttribute("username") as? String
            ?: return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()

        val capabilities = servletRequest.getAttribute("capabilities") as? List<*>
            ?: return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()

        if ("submission:create" !in capabilities.map { it.toString() }) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build()
        }

        return try {
            val response = submissionService.createSubmission(request, username)
            ResponseEntity.status(HttpStatus.CREATED).body(response)
        } catch (e: IllegalArgumentException) {
            ResponseEntity.badRequest().build()
        }
    }

    @GetMapping
    @Operation(summary = "Get all submissions", description = "Retrieves all submissions (admin only)")
    fun getAllSubmissions(servletRequest: HttpServletRequest): ResponseEntity<List<SubmissionResponse>> {
        val capabilities = servletRequest.getAttribute("capabilities") as? List<*>
            ?: return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()

        if ("submission:manage" !in capabilities.map { it.toString() }) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build()
        }

        val submissions = submissionService.getAllSubmissions()
        return ResponseEntity.ok(submissions)
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get submission by ID", description = "Retrieves a specific submission by ID")
    fun getSubmissionById(
        @PathVariable id: Long,
        servletRequest: HttpServletRequest
    ): ResponseEntity<SubmissionResponse> {
        val capabilities = servletRequest.getAttribute("capabilities") as? List<*>
            ?: return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()

        if ("submission:read" !in capabilities.map { it.toString() }) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build()
        }

        return try {
            val submission = submissionService.getSubmissionById(id)
            ResponseEntity.ok(submission)
        } catch (e: IllegalArgumentException) {
            ResponseEntity.notFound().build()
        }
    }

    @GetMapping("/conference/{conferenceId}")
    @Operation(summary = "Get submissions by conference", description = "Retrieves all submissions for a conference")
    fun getSubmissionsByConference(@PathVariable conferenceId: Long): ResponseEntity<List<SubmissionResponse>> {
        val submissions = submissionService.getSubmissionsByConference(conferenceId)
        return ResponseEntity.ok(submissions)
    }

    @GetMapping("/my")
    @Operation(summary = "Get my submissions", description = "Retrieves submissions by current user")
    fun getMySubmissions(servletRequest: HttpServletRequest): ResponseEntity<List<SubmissionResponse>> {
        val username = servletRequest.getAttribute("username") as? String
            ?: return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()

        val submissions = submissionService.getSubmissionsByAuthor(username)
        return ResponseEntity.ok(submissions)
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update submission", description = "Updates an existing submission (author only)")
    fun updateSubmission(
        @PathVariable id: Long,
        @RequestBody request: SubmissionRequest,
        servletRequest: HttpServletRequest
    ): ResponseEntity<SubmissionResponse> {
        val username = servletRequest.getAttribute("username") as? String
            ?: return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()

        val capabilities = servletRequest.getAttribute("capabilities") as? List<*>
            ?: return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()

        if ("submission:update" !in capabilities.map { it.toString() }) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build()
        }

        return try {
            val response = submissionService.updateSubmission(id, request, username)
            ResponseEntity.ok(response)
        } catch (e: IllegalArgumentException) {
            ResponseEntity.badRequest().build()
        }
    }

    @PostMapping("/{id}/paper")
    @Operation(summary = "Upload paper file", description = "Uploads the paper file for a submission (author only)")
    fun uploadPaper(
        @PathVariable id: Long,
        @RequestParam("file") file: MultipartFile,
        servletRequest: HttpServletRequest
    ): ResponseEntity<SubmissionResponse> {
        val username = servletRequest.getAttribute("username") as? String
            ?: return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()

        return try {
            val response = submissionService.uploadPaper(id, file, username)
            ResponseEntity.ok(response)
        } catch (e: IllegalArgumentException) {
            ResponseEntity.badRequest().build()
        }
    }

    @GetMapping("/{id}/paper")
    @Operation(summary = "Download paper file", description = "Downloads the paper file for a submission")
    fun getPaper(
        @PathVariable id: Long,
        servletRequest: HttpServletRequest
    ): ResponseEntity<ByteArray> {
        val capabilities = servletRequest.getAttribute("capabilities") as? List<*>
            ?: return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()

        if ("submission:read" !in capabilities.map { it.toString() }) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build()
        }

        return try {
            val (paper, type, name) = submissionService.getPaper(id)
            val headers = HttpHeaders()
            headers.contentType = MediaType.parseMediaType(type)
            headers.setContentDispositionFormData("attachment", name)
            
            ResponseEntity.ok()
                .headers(headers)
                .body(paper)
        } catch (e: IllegalArgumentException) {
            ResponseEntity.notFound().build()
        }
    }

    @PostMapping("/{id}/review")
    @Operation(summary = "Review submission", description = "Reviews a submission and updates its status (reviewer only)")
    fun reviewSubmission(
        @PathVariable id: Long,
        @RequestBody review: ReviewRequest,
        servletRequest: HttpServletRequest
    ): ResponseEntity<SubmissionResponse> {
        val username = servletRequest.getAttribute("username") as? String
            ?: return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()

        val capabilities = servletRequest.getAttribute("capabilities") as? List<*>
            ?: return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()

        if ("submission:review" !in capabilities.map { it.toString() }) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build()
        }

        return try {
            val response = submissionService.reviewSubmission(id, review, username)
            ResponseEntity.ok(response)
        } catch (e: IllegalArgumentException) {
            ResponseEntity.badRequest().build()
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete submission", description = "Deletes a submission (author only)")
    fun deleteSubmission(
        @PathVariable id: Long,
        servletRequest: HttpServletRequest
    ): ResponseEntity<Void> {
        val username = servletRequest.getAttribute("username") as? String
            ?: return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()

        return try {
            submissionService.deleteSubmission(id, username)
            ResponseEntity.noContent().build()
        } catch (e: IllegalArgumentException) {
            ResponseEntity.badRequest().build()
        }
    }
}
