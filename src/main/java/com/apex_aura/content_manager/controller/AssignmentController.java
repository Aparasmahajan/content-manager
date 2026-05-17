package com.apex_aura.content_manager.controller;

import com.apex_aura.content_manager.dto.ResponseDTO;
import com.apex_aura.content_manager.service.AssignmentService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/assignment")
public class AssignmentController {

    private final AssignmentService assignmentService;

    public AssignmentController(AssignmentService assignmentService) {
        this.assignmentService = assignmentService;
    }

    @PostMapping
    ResponseDTO createAssignment(@RequestBody Map<String, Object> body, HttpServletRequest request) {
        Long userId = Long.valueOf(request.getHeader("userId"));
        return assignmentService.createAssignment(body, userId);
    }

    @GetMapping("/folder/{folderId}")
    ResponseDTO getByFolder(@PathVariable Long folderId) {
        return assignmentService.getAssignmentsByFolder(folderId);
    }

    @PostMapping("/submit")
    ResponseDTO submit(@RequestBody Map<String, Object> body, HttpServletRequest request) {
        Long studentId = Long.valueOf(request.getHeader("userId"));
        return assignmentService.submitAssignment(body, studentId);
    }

    @GetMapping("/submissions/{assignmentId}")
    ResponseDTO getSubmissions(@PathVariable Long assignmentId) {
        return assignmentService.getSubmissions(assignmentId);
    }

    @PostMapping("/grade")
    ResponseDTO grade(@RequestBody Map<String, Object> body) {
        return assignmentService.gradeSubmission(body);
    }

    @DeleteMapping("/{assignmentId}")
    ResponseDTO deleteAssignment(@PathVariable Long assignmentId, HttpServletRequest request) {
        Long userId = Long.valueOf(request.getHeader("userId"));
        return assignmentService.deleteAssignment(assignmentId, userId);
    }

    @GetMapping("/student/{studentId}")
    ResponseDTO getStudentSubmissions(@PathVariable Long studentId) {
        return assignmentService.getStudentSubmissions(studentId);
    }
}