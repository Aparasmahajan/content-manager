package com.apex_aura.content_manager.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.ZoneId;
import java.time.ZonedDateTime;

@Entity
@Table(name = "folder_exams")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class FolderExam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long examId;

    @Column(nullable = false)
    private Long folderId;

    @Column(nullable = false, length = 100)
    private String examCode;

    @Column(nullable = false, length = 300)
    private String examTitle;

    @Column(nullable = false)
    private Long assignedByUserId;

    @Column(length = 20)
    private String availableFrom; // "YYYY-MM-DDTHH:mm"

    @Column(length = 20)
    private String availableUntil; // "YYYY-MM-DDTHH:mm"

    @Lob
    private String instructions;

    @Column(nullable = false, updatable = false)
    private ZonedDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
    }
}