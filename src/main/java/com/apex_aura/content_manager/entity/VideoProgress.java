package com.apex_aura.content_manager.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.ZoneId;
import java.time.ZonedDateTime;

@Entity
@Table(name = "video_progress",
        uniqueConstraints = @UniqueConstraint(columnNames = {"student_id", "content_id"}))
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class VideoProgress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long progressId;

    @Column(name = "student_id", nullable = false)
    private Long studentId;

    @Column(name = "content_id", nullable = false)
    private Long contentId;

    @Column(nullable = false)
    private Long folderId;

    private Integer watchedSeconds;

    private Integer totalSeconds;

    private Double percentWatched;

    @Column(nullable = false)
    private Boolean completed = false;

    @Column(nullable = false)
    private ZonedDateTime lastWatchedAt;

    @PrePersist
    protected void onCreate() {
        this.lastWatchedAt = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
    }

    @PreUpdate
    protected void onUpdate() {
        this.lastWatchedAt = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
    }
}