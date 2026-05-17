package com.apex_aura.content_manager.controller;

import com.apex_aura.content_manager.dto.ResponseDTO;
import com.apex_aura.content_manager.service.VideoProgressService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/progress")
public class VideoProgressController {

    private final VideoProgressService videoProgressService;

    public VideoProgressController(VideoProgressService videoProgressService) {
        this.videoProgressService = videoProgressService;
    }

    @PostMapping("/upsert")
    ResponseDTO upsertProgress(@RequestBody Map<String, Object> body, HttpServletRequest request) {
        body.put("studentId", Long.valueOf(request.getHeader("userId")));
        return videoProgressService.upsertProgress(body);
    }

    @GetMapping("/student/{studentId}")
    ResponseDTO getStudentProgress(@PathVariable Long studentId) {
        return videoProgressService.getProgressForStudent(studentId);
    }

    @GetMapping("/student/{studentId}/folder/{folderId}")
    ResponseDTO getStudentFolderProgress(@PathVariable Long studentId, @PathVariable Long folderId) {
        return videoProgressService.getProgressForStudentInFolder(studentId, folderId);
    }
}