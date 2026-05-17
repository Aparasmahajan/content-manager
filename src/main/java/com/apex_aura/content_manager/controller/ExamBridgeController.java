package com.apex_aura.content_manager.controller;

import com.apex_aura.content_manager.dto.ResponseDTO;
import com.apex_aura.content_manager.repository.FolderExamRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/exam")
@RequiredArgsConstructor
public class ExamBridgeController {

    private final FolderExamRepository folderExamRepository;
    private final RestTemplate restTemplate;

    @Value("${exam.base-url:http://localhost:8092/exam}")
    private String examBaseUrl;

    @Value("${exam.admin.username:admin}")
    private String examAdminUser;

    @Value("${exam.admin.password:azaLio@2002-18-06}")
    private String examAdminPass;

    @PostMapping("/generate-link")
    ResponseDTO generateLink(@RequestBody Map<String, Object> body, HttpServletRequest request) {
        try {
            Long examId = Long.valueOf(body.get("examId").toString());

            var folderExam = folderExamRepository.findById(examId).orElse(null);
            if (folderExam == null) {
                return ResponseDTO.builder().status("FAILURE").message("Exam not found").responseCode(5404).build();
            }

            String examCode = folderExam.getExamCode();
            String userName  = body.getOrDefault("userName",  "Student").toString();
            String userEmail = body.getOrDefault("userEmail", "").toString();
            int validFor     = body.containsKey("validForMinutes")
                    ? Integer.parseInt(body.get("validForMinutes").toString()) : 120;
            String validFrom  = body.containsKey("validFromIso")  ? body.get("validFromIso").toString()  : null;
            String validUntil = body.containsKey("validUntilIso") ? body.get("validUntilIso").toString() : null;

            String credentials = Base64.getEncoder()
                    .encodeToString((examAdminUser + ":" + examAdminPass).getBytes());
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", "Basic " + credentials);
            headers.setContentType(MediaType.APPLICATION_JSON);

            Map<String, Object> payload = new HashMap<>();
            payload.put("userName",        userName);
            payload.put("userEmail",       userEmail);
            payload.put("validForMinutes", validFor);
            if (validFrom  != null) payload.put("validFromIso",  validFrom);
            if (validUntil != null) payload.put("validUntilIso", validUntil);

            HttpEntity<Map<String, Object>> reqEntity = new HttpEntity<>(payload, headers);

            ResponseEntity<Map> response = restTemplate.exchange(
                    examBaseUrl + "/api/admin/exams/by-code/" + examCode + "/generate-link",
                    HttpMethod.POST,
                    reqEntity,
                    Map.class
            );

            return ResponseDTO.builder()
                    .status("SUCCESS")
                    .message("Link generated")
                    .responseCode(2000)
                    .data(response.getBody())
                    .build();
        } catch (Exception e) {
            return ResponseDTO.builder().status("FAILURE").message(e.getMessage()).responseCode(5000).build();
        }
    }
}