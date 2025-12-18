package com.proctoring.system.service;

import com.proctoring.system.dto.ViolationRequest;
import com.proctoring.system.model.ExamSession;
import com.proctoring.system.model.ViolationLog;
import com.proctoring.system.repository.ExamSessionRepository;
import com.proctoring.system.repository.ViolationLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProctoringService {

    private final ViolationLogRepository violationLogRepository;
    private final ExamSessionRepository examSessionRepository;
    private final SimpMessagingTemplate messagingTemplate;

    public void logViolation(ViolationRequest request) {
        ExamSession session = examSessionRepository.findById(request.getSessionId())
                .orElseThrow(() -> new RuntimeException("Session not found"));

        if (session.getStatus().name().equals("SUBMITTED")) {
            return; // Ignore violations after submission
        }

        // Calculate penalty
        int penalty = 0;
        switch (request.getType()) {
            case FACE_NOT_FOUND:
                penalty = 5;
                break;
            case MULTIPLE_FACES:
                penalty = 10;
                break;
            case TAB_SWITCH:
                penalty = 15;
                break;
            case DEVICE_DETECTED:
                penalty = 20;
                break;
            case NOISE_DETECTED:
                penalty = 2; // Warning
                break;
        }

        int newScore = Math.max(0, session.getIntegrityScore() - penalty);
        session.setIntegrityScore(newScore);
        examSessionRepository.save(session);

        ViolationLog log = ViolationLog.builder()
                .session(session)
                .violationType(request.getType())
                .timestamp(LocalDateTime.now())
                .message(request.getMessage())
                .evidence(request.getEvidence())
                .build();
        
        violationLogRepository.save(log);

        // Notify Examiner (via WebSocket)
        // Topic: /topic/exam/{examId}/alerts
        messagingTemplate.convertAndSend(
                "/topic/exam/" + session.getExam().getId() + "/alerts",
                log
        );
    }
    
    public List<ViolationLog> getSessionViolations(Long sessionId) {
        return violationLogRepository.findBySessionId(sessionId);
    }
}
