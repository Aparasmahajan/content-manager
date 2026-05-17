package com.apex_aura.content_manager.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.ZoneId;
import java.time.ZonedDateTime;

@Entity
@Table(name = "assignments")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Assignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long assignmentId;

    @Column(nullable = false)
    private Long folderId;

    @Column(nullable = false, length = 300)
    private String title;

    @Lob
    private String description;

    private String fileUrl;

    // LINK (default) | TEXT | EXAM
    @Column(length = 20)
    private String assignmentType = "LINK";

    @Lob
    private String textContent; // used when assignmentType = TEXT

    @Column(length = 100)
    private String examCode; // used when assignmentType = EXAM

    @Column(length = 10)
    private String dueDate; // "YYYY-MM-DD"

    @Column(nullable = false)
    private Long postedByUserId;

    @Column(nullable = false, updatable = false)
    private ZonedDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
    }
}