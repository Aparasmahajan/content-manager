package com.apex_aura.content_manager.controller;

import com.apex_aura.content_manager.dto.ResponseDTO;
import com.apex_aura.content_manager.service.FolderExamService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/folderExam")
public class FolderExamController {

    private final FolderExamService folderExamService;

    public FolderExamController(FolderExamService folderExamService) {
        this.folderExamService = folderExamService;
    }

    @PostMapping
    ResponseDTO assignExam(@RequestBody Map<String, Object> body, HttpServletRequest request) {
        Long userId = Long.valueOf(request.getHeader("userId"));
        return folderExamService.assignExam(body, userId);
    }

    @GetMapping("/folder/{folderId}")
    ResponseDTO getExamsByFolder(@PathVariable Long folderId) {
        return folderExamService.getExamsByFolder(folderId);
    }

    @DeleteMapping("/{examId}")
    ResponseDTO deleteExam(@PathVariable Long examId) {
        return folderExamService.deleteExam(examId);
    }
}