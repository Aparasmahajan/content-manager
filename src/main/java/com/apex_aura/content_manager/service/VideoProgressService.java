package com.apex_aura.content_manager.service;

import com.apex_aura.content_manager.dto.ResponseDTO;

import java.util.Map;

public interface VideoProgressService {
    ResponseDTO upsertProgress(Map<String, Object> body);
    ResponseDTO getProgressForStudent(Long studentId);
    ResponseDTO getProgressForStudentInFolder(Long studentId, Long folderId);
}