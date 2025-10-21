package com.conference.service.repository

import com.conference.service.model.Conference
import com.conference.service.model.Submission
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface ConferenceRepository : JpaRepository<Conference, Long> {
    fun findByStatus(status: String): List<Conference>
    fun findByOrganizerUsername(username: String): List<Conference>
}

@Repository
interface SubmissionRepository : JpaRepository<Submission, Long> {
    fun findByConferenceId(conferenceId: Long): List<Submission>
    fun findByAuthorUsername(username: String): List<Submission>
    fun findByConferenceIdAndStatus(conferenceId: Long, status: String): List<Submission>
}
