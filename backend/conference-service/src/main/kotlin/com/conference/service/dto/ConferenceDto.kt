package com.conference.service.dto

import java.time.LocalDate
import java.time.LocalDateTime

data class ConferenceRequest(
    val name: String,
    val description: String?,
    val startDate: LocalDate,
    val endDate: LocalDate,
    val location: String?,
    val website: String?,
    val status: String = "DRAFT"
)

data class ConferenceResponse(
    val id: Long,
    val name: String,
    val description: String?,
    val startDate: LocalDate,
    val endDate: LocalDate,
    val location: String?,
    val website: String?,
    val organizerUsername: String?,
    val hasLogo: Boolean,
    val logoImageType: String?,
    val status: String,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime?
)

data class SubmissionRequest(
    val conferenceId: Long,
    val title: String,
    val abstract: String?,
    val authors: List<String> = listOf()
)

data class SubmissionResponse(
    val id: Long,
    val conferenceId: Long,
    val conferenceName: String?,
    val title: String,
    val abstract: String?,
    val authorUsername: String,
    val authors: List<String>,
    val hasPaperFile: Boolean,
    val paperFileType: String?,
    val paperFileName: String?,
    val status: String,
    val reviewerComments: String?,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime?
)

data class ReviewRequest(
    val status: String, // ACCEPTED, REJECTED, REVISION_REQUIRED
    val comments: String?
)
