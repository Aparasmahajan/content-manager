package com.apex_aura.content_manager.service.serviceImpl;

import com.apex_aura.content_manager.dto.ResponseDTO;
import com.apex_aura.content_manager.entity.Assignment;
import com.apex_aura.content_manager.entity.AssignmentSubmission;
import com.apex_aura.content_manager.repository.AssignmentRepository;
import com.apex_aura.content_manager.repository.AssignmentSubmissionRepository;
import com.apex_aura.content_manager.service.AssignmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AssignmentServiceImpl implements AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final AssignmentSubmissionRepository submissionRepository;

    @Override
    public ResponseDTO createAssignment(Map<String, Object> body, Long userId) {
        try {
            String type = body.get("assignmentType") != null ? body.get("assignmentType").toString() : "LINK";
            Assignment a = Assignment.builder()
                    .folderId(Long.valueOf(body.get("folderId").toString()))
                    .title((String) body.get("title"))
                    .description(body.get("description") != null ? (String) body.get("description") : null)
                    .assignmentType(type)
                    .fileUrl(body.get("fileUrl") != null ? (String) body.get("fileUrl") : null)
                    .textContent(body.get("textContent") != null ? (String) body.get("textContent") : null)
                    .examCode(body.get("examCode") != null ? (String) body.get("examCode") : null)
                    .dueDate(body.get("dueDate") != null ? (String) body.get("dueDate") : null)
                    .postedByUserId(userId)
                    .build();
            Assignment saved = assignmentRepository.save(a);
            return ResponseDTO.builder().status("SUCCESS").message("Assignment created").responseCode(2000).data(saved).build();
        } catch (Exception e) {
            return ResponseDTO.builder().status("FAILURE").message(e.getMessage()).responseCode(5000).build();
        }
    }

    @Override
    public ResponseDTO getAssignmentsByFolder(Long folderId) {
        try {
            List<Assignment> list = assignmentRepository.findByFolderIdOrderByCreatedAtDesc(folderId);
            return ResponseDTO.builder().status("SUCCESS").message("SUCCESS").responseCode(2000).data(list).build();
        } catch (Exception e) {
            return ResponseDTO.builder().status("FAILURE").message(e.getMessage()).responseCode(5000).build();
        }
    }

    @Override
    public ResponseDTO submitAssignment(Map<String, Object> body, Long studentId) {
        try {
            Long assignmentId = Long.valueOf(body.get("assignmentId").toString());

            Optional<AssignmentSubmission> existing = submissionRepository.findByAssignmentIdAndStudentId(assignmentId, studentId);
            AssignmentSubmission sub = existing.orElseGet(() -> AssignmentSubmission.builder()
                    .assignmentId(assignmentId)
                    .studentId(studentId)
                    .build());

            if (body.get("submissionType") != null) sub.setSubmissionType(body.get("submissionType").toString());
            if (body.get("fileUrl") != null) sub.setFileUrl((String) body.get("fileUrl"));
            if (body.get("textResponse") != null) sub.setTextResponse((String) body.get("textResponse"));
            if (body.get("examLink") != null) sub.setExamLink((String) body.get("examLink"));

            AssignmentSubmission saved = submissionRepository.save(sub);
            return ResponseDTO.builder().status("SUCCESS").message("Submitted").responseCode(2000).data(saved).build();
        } catch (Exception e) {
            return ResponseDTO.builder().status("FAILURE").message(e.getMessage()).responseCode(5000).build();
        }
    }

    @Override
    public ResponseDTO getSubmissions(Long assignmentId) {
        try {
            List<AssignmentSubmission> list = submissionRepository.findByAssignmentId(assignmentId);
            return ResponseDTO.builder().status("SUCCESS").message("SUCCESS").responseCode(2000).data(list).build();
        } catch (Exception e) {
            return ResponseDTO.builder().status("FAILURE").message(e.getMessage()).responseCode(5000).build();
        }
    }

    @Override
    public ResponseDTO gradeSubmission(Map<String, Object> body) {
        try {
            Long submissionId = Long.valueOf(body.get("submissionId").toString());
            return submissionRepository.findById(submissionId).map(sub -> {
                if (body.get("grade") != null) sub.setGrade((String) body.get("grade"));
                if (body.get("feedback") != null) sub.setFeedback((String) body.get("feedback"));
                AssignmentSubmission saved = submissionRepository.save(sub);
                return ResponseDTO.builder().status("SUCCESS").message("Graded").responseCode(2000).data(saved).build();
            }).orElseGet(() -> ResponseDTO.builder().status("FAILURE").message("Submission not found").responseCode(5404).build());
        } catch (Exception e) {
            return ResponseDTO.builder().status("FAILURE").message(e.getMessage()).responseCode(5000).build();
        }
    }

    @Override
    public ResponseDTO deleteAssignment(Long assignmentId, Long userId) {
        try {
            return assignmentRepository.findById(assignmentId).map(a -> {
                assignmentRepository.delete(a);
                return ResponseDTO.builder().status("SUCCESS").message("Deleted").responseCode(2000).build();
            }).orElseGet(() -> ResponseDTO.builder().status("FAILURE").message("Assignment not found").responseCode(5404).build());
        } catch (Exception e) {
            return ResponseDTO.builder().status("FAILURE").message(e.getMessage()).responseCode(5000).build();
        }
    }

    @Override
    public ResponseDTO getStudentSubmissions(Long studentId) {
        try {
            List<AssignmentSubmission> list = submissionRepository.findByStudentId(studentId);
            return ResponseDTO.builder().status("SUCCESS").message("SUCCESS").responseCode(2000).data(list).build();
        } catch (Exception e) {
            return ResponseDTO.builder().status("FAILURE").message(e.getMessage()).responseCode(5000).build();
        }
    }
}