package com.conference.service.service

import com.conference.service.dto.ReviewRequest
import com.conference.service.dto.SubmissionRequest
import com.conference.service.dto.SubmissionResponse
import com.conference.service.model.Submission
import com.conference.service.repository.ConferenceRepository
import com.conference.service.repository.SubmissionRepository
import org.springframework.stereotype.Service
import org.springframework.web.multipart.MultipartFile
import java.time.LocalDateTime

@Service
class SubmissionService(
    private val submissionRepository: SubmissionRepository,
    private val conferenceRepository: ConferenceRepository
) {

    fun createSubmission(request: SubmissionRequest, username: String): SubmissionResponse {
        val conference = conferenceRepository.findById(request.conferenceId)
            .orElseThrow { IllegalArgumentException("Conference not found") }

        val submission = Submission(
            conference = conference,
            title = request.title,
            abstract = request.abstract,
            authorUsername = username,
            authors = request.authors.toMutableList()
        )

        val saved = submissionRepository.save(submission)
        return mapToResponse(saved)
    }

    fun getAllSubmissions(): List<SubmissionResponse> {
        return submissionRepository.findAll().map { mapToResponse(it) }
    }

    fun getSubmissionById(id: Long): SubmissionResponse {
        val submission = submissionRepository.findById(id)
            .orElseThrow { IllegalArgumentException("Submission not found") }
        return mapToResponse(submission)
    }

    fun getSubmissionsByConference(conferenceId: Long): List<SubmissionResponse> {
        return submissionRepository.findByConferenceId(conferenceId).map { mapToResponse(it) }
    }

    fun getSubmissionsByAuthor(username: String): List<SubmissionResponse> {
        return submissionRepository.findByAuthorUsername(username).map { mapToResponse(it) }
    }

    fun updateSubmission(id: Long, request: SubmissionRequest, username: String): SubmissionResponse {
        val submission = submissionRepository.findById(id)
            .orElseThrow { IllegalArgumentException("Submission not found") }

        if (submission.authorUsername != username) {
            throw IllegalArgumentException("Only author can update submission")
        }

        val conference = conferenceRepository.findById(request.conferenceId)
            .orElseThrow { IllegalArgumentException("Conference not found") }

        val updated = submission.copy(
            conference = conference,
            title = request.title,
            abstract = request.abstract,
            authors = request.authors.toMutableList(),
            updatedAt = LocalDateTime.now()
        )

        val saved = submissionRepository.save(updated)
        return mapToResponse(saved)
    }

    fun uploadPaper(id: Long, file: MultipartFile, username: String): SubmissionResponse {
        val submission = submissionRepository.findById(id)
            .orElseThrow { IllegalArgumentException("Submission not found") }

        if (submission.authorUsername != username) {
            throw IllegalArgumentException("Only author can upload paper")
        }

        val updated = submission.copy(
            paperFile = file.bytes,
            paperFileType = file.contentType,
            paperFileName = file.originalFilename,
            updatedAt = LocalDateTime.now()
        )

        val saved = submissionRepository.save(updated)
        return mapToResponse(saved)
    }

    fun getPaper(id: Long): Triple<ByteArray, String, String> {
        val submission = submissionRepository.findById(id)
            .orElseThrow { IllegalArgumentException("Submission not found") }

        val paper = submission.paperFile ?: throw IllegalArgumentException("No paper found")
        val type = submission.paperFileType ?: "application/pdf"
        val name = submission.paperFileName ?: "paper.pdf"

        return Triple(paper, type, name)
    }

    fun reviewSubmission(id: Long, request: ReviewRequest, username: String): SubmissionResponse {
        val submission = submissionRepository.findById(id)
            .orElseThrow { IllegalArgumentException("Submission not found") }

        val updated = submission.copy(
            status = request.status,
            reviewerComments = request.comments,
            updatedAt = LocalDateTime.now()
        )

        val saved = submissionRepository.save(updated)
        return mapToResponse(saved)
    }

    fun deleteSubmission(id: Long, username: String) {
        val submission = submissionRepository.findById(id)
            .orElseThrow { IllegalArgumentException("Submission not found") }

        if (submission.authorUsername != username) {
            throw IllegalArgumentException("Only author can delete submission")
        }

        submissionRepository.delete(submission)
    }

    private fun mapToResponse(submission: Submission): SubmissionResponse {
        return SubmissionResponse(
            id = submission.id!!,
            conferenceId = submission.conference.id!!,
            conferenceName = submission.conference.name,
            title = submission.title,
            abstract = submission.abstract,
            authorUsername = submission.authorUsername,
            authors = submission.authors,
            hasPaperFile = submission.paperFile != null,
            paperFileType = submission.paperFileType,
            paperFileName = submission.paperFileName,
            status = submission.status,
            reviewerComments = submission.reviewerComments,
            createdAt = submission.createdAt,
            updatedAt = submission.updatedAt
        )
    }
}
