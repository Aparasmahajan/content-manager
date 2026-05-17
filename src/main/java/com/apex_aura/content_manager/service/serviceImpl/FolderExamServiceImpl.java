package com.apex_aura.content_manager.service.serviceImpl;

import com.apex_aura.content_manager.dto.ResponseDTO;
import com.apex_aura.content_manager.entity.FolderExam;
import com.apex_aura.content_manager.repository.FolderExamRepository;
import com.apex_aura.content_manager.service.FolderExamService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class FolderExamServiceImpl implements FolderExamService {

    private final FolderExamRepository folderExamRepository;

    @Override
    public ResponseDTO assignExam(Map<String, Object> body, Long userId) {
        try {
            FolderExam exam = FolderExam.builder()
                    .folderId(Long.valueOf(body.get("folderId").toString()))
                    .examCode((String) body.get("examCode"))
                    .examTitle((String) body.get("examTitle"))
                    .assignedByUserId(userId)
                    .availableFrom(body.get("availableFrom") != null ? (String) body.get("availableFrom") : null)
                    .availableUntil(body.get("availableUntil") != null ? (String) body.get("availableUntil") : null)
                    .instructions(body.get("instructions") != null ? (String) body.get("instructions") : null)
                    .build();
            FolderExam saved = folderExamRepository.save(exam);
            return ResponseDTO.builder().status("SUCCESS").message("Exam assigned").responseCode(2000).data(saved).build();
        } catch (Exception e) {
            return ResponseDTO.builder().status("FAILURE").message(e.getMessage()).responseCode(5000).build();
        }
    }

    @Override
    public ResponseDTO getExamsByFolder(Long folderId) {
        try {
            List<FolderExam> list = folderExamRepository.findByFolderIdOrderByCreatedAtDesc(folderId);
            return ResponseDTO.builder().status("SUCCESS").message("SUCCESS").responseCode(2000).data(list).build();
        } catch (Exception e) {
            return ResponseDTO.builder().status("FAILURE").message(e.getMessage()).responseCode(5000).build();
        }
    }

    @Override
    public ResponseDTO deleteExam(Long examId) {
        return folderExamRepository.findById(examId).map(exam -> {
            folderExamRepository.delete(exam);
            return ResponseDTO.builder().status("SUCCESS").message("Exam removed").responseCode(2000).build();
        }).orElseGet(() -> ResponseDTO.builder().status("FAILURE").message("Exam not found").responseCode(5404).build());
    }
}