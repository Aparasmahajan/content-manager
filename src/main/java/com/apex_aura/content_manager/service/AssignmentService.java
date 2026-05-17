package com.apex_aura.content_manager.service;

import com.apex_aura.content_manager.dto.ResponseDTO;

import java.util.Map;

public interface AssignmentService {
    ResponseDTO createAssignment(Map<String, Object> body, Long userId);
    ResponseDTO getAssignmentsByFolder(Long folderId);
    ResponseDTO submitAssignment(Map<String, Object> body, Long studentId);
    ResponseDTO getSubmissions(Long assignmentId);
    ResponseDTO gradeSubmission(Map<String, Object> body);
    ResponseDTO getStudentSubmissions(Long studentId);
    ResponseDTO deleteAssignment(Long assignmentId, Long userId);
}