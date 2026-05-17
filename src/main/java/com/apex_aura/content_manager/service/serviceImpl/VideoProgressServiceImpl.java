package com.apex_aura.content_manager.service.serviceImpl;

import com.apex_aura.content_manager.dto.ResponseDTO;
import com.apex_aura.content_manager.entity.VideoProgress;
import com.apex_aura.content_manager.repository.VideoProgressRepository;
import com.apex_aura.content_manager.service.VideoProgressService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class VideoProgressServiceImpl implements VideoProgressService {

    private final VideoProgressRepository videoProgressRepository;

    @Override
    public ResponseDTO upsertProgress(Map<String, Object> body) {
        try {
            Long studentId = Long.valueOf(body.get("studentId").toString());
            Long contentId = Long.valueOf(body.get("contentId").toString());
            Long folderId = Long.valueOf(body.get("folderId").toString());
            Integer watchedSeconds = body.get("watchedSeconds") != null ? Integer.valueOf(body.get("watchedSeconds").toString()) : 0;
            Integer totalSeconds = body.get("totalSeconds") != null ? Integer.valueOf(body.get("totalSeconds").toString()) : 0;

            double percent = totalSeconds > 0 ? (watchedSeconds * 100.0 / totalSeconds) : 0;
            boolean completed = percent >= 90;

            Optional<VideoProgress> existing = videoProgressRepository.findByStudentIdAndContentId(studentId, contentId);
            VideoProgress progress = existing.orElseGet(() -> VideoProgress.builder()
                    .studentId(studentId)
                    .contentId(contentId)
                    .folderId(folderId)
                    .build());

            progress.setWatchedSeconds(watchedSeconds);
            progress.setTotalSeconds(totalSeconds);
            progress.setPercentWatched(Math.round(percent * 10.0) / 10.0);
            progress.setCompleted(completed);

            VideoProgress saved = videoProgressRepository.save(progress);
            return ResponseDTO.builder().status("SUCCESS").message("Progress saved").responseCode(2000).data(saved).build();
        } catch (Exception e) {
            return ResponseDTO.builder().status("FAILURE").message(e.getMessage()).responseCode(5000).build();
        }
    }

    @Override
    public ResponseDTO getProgressForStudent(Long studentId) {
        try {
            List<VideoProgress> list = videoProgressRepository.findByStudentId(studentId);
            return ResponseDTO.builder().status("SUCCESS").message("SUCCESS").responseCode(2000).data(list).build();
        } catch (Exception e) {
            return ResponseDTO.builder().status("FAILURE").message(e.getMessage()).responseCode(5000).build();
        }
    }

    @Override
    public ResponseDTO getProgressForStudentInFolder(Long studentId, Long folderId) {
        try {
            List<VideoProgress> list = videoProgressRepository.findByStudentIdAndFolderId(studentId, folderId);
            return ResponseDTO.builder().status("SUCCESS").message("SUCCESS").responseCode(2000).data(list).build();
        } catch (Exception e) {
            return ResponseDTO.builder().status("FAILURE").message(e.getMessage()).responseCode(5000).build();
        }
    }
}