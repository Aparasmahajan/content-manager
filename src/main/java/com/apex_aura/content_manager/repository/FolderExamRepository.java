package com.apex_aura.content_manager.repository;

import com.apex_aura.content_manager.entity.FolderExam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FolderExamRepository extends JpaRepository<FolderExam, Long> {

    List<FolderExam> findByFolderIdOrderByCreatedAtDesc(Long folderId);
}