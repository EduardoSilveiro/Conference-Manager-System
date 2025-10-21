package com.conference.service.model

import jakarta.persistence.*
import java.time.LocalDate
import java.time.LocalDateTime

@Entity
@Table(name = "conferences")
data class Conference(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false)
    val name: String,

    @Column(length = 2000)
    val description: String? = null,

    @Column(nullable = false)
    val startDate: LocalDate,

    @Column(nullable = false)
    val endDate: LocalDate,

    @Column
    val location: String? = null,

    @Column
    val website: String? = null,

    @Column
    val organizerUsername: String? = null,

    @Lob
    @Column(name = "logo_image", columnDefinition = "BLOB")
    val logoImage: ByteArray? = null,

    @Column
    val logoImageType: String? = null,

    @Column(nullable = false)
    val status: String = "DRAFT", // DRAFT, PUBLISHED, ONGOING, COMPLETED, CANCELLED

    @Column(nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),

    @Column
    val updatedAt: LocalDateTime? = null
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as Conference

        if (id != other.id) return false

        return true
    }

    override fun hashCode(): Int {
        return id?.hashCode() ?: 0
    }
}

@Entity
@Table(name = "submissions")
data class Submission(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "conference_id", nullable = false)
    val conference: Conference,

    @Column(nullable = false)
    val title: String,

    @Column(length = 5000)
    val abstract: String? = null,

    @Column
    val authorUsername: String,

    @ElementCollection
    @CollectionTable(name = "submission_authors", joinColumns = [JoinColumn(name = "submission_id")])
    @Column(name = "author")
    val authors: MutableList<String> = mutableListOf(),

    @Lob
    @Column(name = "paper_file", columnDefinition = "BLOB")
    val paperFile: ByteArray? = null,

    @Column
    val paperFileType: String? = null,

    @Column
    val paperFileName: String? = null,

    @Column(nullable = false)
    val status: String = "SUBMITTED", // SUBMITTED, UNDER_REVIEW, ACCEPTED, REJECTED, REVISION_REQUIRED

    @Column
    val reviewerComments: String? = null,

    @Column(nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),

    @Column
    val updatedAt: LocalDateTime? = null
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as Submission

        if (id != other.id) return false

        return true
    }

    override fun hashCode(): Int {
        return id?.hashCode() ?: 0
    }
}
