package com.apex_aura.content_manager.repository;

import com.apex_aura.content_manager.entity.VideoProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VideoProgressRepository extends JpaRepository<VideoProgress, Long> {

    Optional<VideoProgress> findByStudentIdAndContentId(Long studentId, Long contentId);

    List<VideoProgress> findByStudentId(Long studentId);

    List<VideoProgress> findByStudentIdAndFolderId(Long studentId, Long folderId);
}