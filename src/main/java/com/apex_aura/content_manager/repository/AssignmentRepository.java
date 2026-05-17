package com.apex_aura.content_manager.repository;

import com.apex_aura.content_manager.entity.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AssignmentRepository extends JpaRepository<Assignment, Long> {

    List<Assignment> findByFolderIdOrderByCreatedAtDesc(Long folderId);
}