package com.example.goaltracker.entities

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import org.hibernate.annotations.CreationTimestamp
import java.time.LocalDate
import java.time.LocalDateTime

@Entity
@Table(name = "gaols")
data class GoalTrackerEntity (
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false)
    var title: String,

    var description: String? = null,

    @Column(nullable = false)
    var targetValue: Double,

    @Column(nullable = false)
    var currentValue: Double,

    @Column(nullable = false)
    var deadline: LocalDate,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var status: GoalStatus,

    @CreationTimestamp
    var createdAt: LocalDateTime? = null,

    @CreationTimestamp
    var updatedAt: LocalDateTime? = null,
)

enum class GoalStatus {
    IN_PROGRESS,
    COMPLETED,
    OVERDUE,
}