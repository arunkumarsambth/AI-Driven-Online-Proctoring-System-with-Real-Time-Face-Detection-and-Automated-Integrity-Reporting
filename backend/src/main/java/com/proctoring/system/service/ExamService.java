package com.proctoring.system.service;

import com.proctoring.system.model.*;
import com.proctoring.system.repository.ExamRepository;
import com.proctoring.system.repository.ExamSessionRepository;
import com.proctoring.system.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExamService {

    private final ExamRepository examRepository;
    private final ExamSessionRepository examSessionRepository;
    private final UserRepository userRepository;

    public Exam createExam(Exam exam, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        
        if (user.getRole() != Role.EXAMINER) {
            throw new RuntimeException("Only examiners can create exams");
        }
        
        exam.setCreatedBy(user);
        
        // Link questions to exam and options to questions
        if (exam.getQuestions() != null) {
            exam.getQuestions().forEach(q -> {
                q.setExam(exam);
                if (q.getOptions() != null) {
                    q.getOptions().forEach(o -> o.setQuestion(q));
                }
            });
        }
        
        return examRepository.save(exam);
    }

    public List<Exam> getAllExams() {
        return examRepository.findAll();
    }

    public Exam getExamById(Long id) {
        return examRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Exam not found"));
    }

    public ExamSession startExam(String accessCode, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        
        Exam exam = examRepository.findByAccessCode(accessCode)
                .orElseThrow(() -> new RuntimeException("Invalid access code"));

        if (LocalDateTime.now().isBefore(exam.getStartTime())) {
            throw new RuntimeException("Exam has not started yet");
        }
        
        if (LocalDateTime.now().isAfter(exam.getEndTime())) {
            throw new RuntimeException("Exam has ended");
        }

        // Check if session already exists
        return examSessionRepository.findByUserIdAndExamId(user.getId(), exam.getId())
                .orElseGet(() -> {
                    ExamSession session = ExamSession.builder()
                            .user(user)
                            .exam(exam)
                            .startTime(LocalDateTime.now())
                            .status(ExamStatus.STARTED)
                            .integrityScore(100)
                            .build();
                    return examSessionRepository.save(session);
                });
    }

    public ExamSession submitExam(Long sessionId) {
        ExamSession session = examSessionRepository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Session not found"));
        
        session.setEndTime(LocalDateTime.now());
        session.setStatus(ExamStatus.SUBMITTED);
        return examSessionRepository.save(session);
    }

    public ExamSession getSessionById(Long sessionId) {
        return examSessionRepository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Session not found"));
    }

    public List<ExamSession> getSessionsByExamId(Long examId) {
        return examSessionRepository.findByExamId(examId);
    }
}
