package com.apex_aura.content_manager.service;

import com.apex_aura.content_manager.dto.ResponseDTO;

import java.util.Map;

public interface FolderExamService {
    ResponseDTO assignExam(Map<String, Object> body, Long userId);
    ResponseDTO getExamsByFolder(Long folderId);
    ResponseDTO deleteExam(Long examId);
}