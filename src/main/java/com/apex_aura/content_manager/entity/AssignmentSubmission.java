package com.apex_aura.content_manager.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.ZoneId;
import java.time.ZonedDateTime;

@Entity
@Table(name = "assignment_submissions",
        uniqueConstraints = @UniqueConstraint(columnNames = {"assignment_id", "student_id"}))
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AssignmentSubmission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long submissionId;

    @Column(name = "assignment_id", nullable = false)
    private Long assignmentId;

    @Column(name = "student_id", nullable = false)
    private Long studentId;

    // TEXT | FILE | EXAM
    @Column(length = 20)
    private String submissionType;

    private String fileUrl;

    @Lob
    private String textResponse;

    private String examLink; // generated exam link if submissionType = EXAM

    @Column(nullable = false, updatable = false)
    private ZonedDateTime submittedAt;

    private String grade;

    @Column(length = 1000)
    private String feedback;

    @PrePersist
    protected void onCreate() {
        this.submittedAt = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
    }
}