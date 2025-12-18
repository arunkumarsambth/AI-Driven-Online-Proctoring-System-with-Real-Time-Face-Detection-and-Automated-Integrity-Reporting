package com.proctoring.system.controller;

import com.proctoring.system.model.Exam;
import com.proctoring.system.model.ExamSession;
import com.proctoring.system.service.ExamService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exams")
@RequiredArgsConstructor
public class ExamController {

    private final ExamService examService;

    @PostMapping
    public ResponseEntity<Exam> createExam(
            @RequestBody Exam exam,
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        return ResponseEntity.ok(examService.createExam(exam, userDetails.getUsername()));
    }

    @GetMapping
    public ResponseEntity<List<Exam>> getAllExams() {
        return ResponseEntity.ok(examService.getAllExams());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Exam> getExam(@PathVariable Long id) {
        return ResponseEntity.ok(examService.getExamById(id));
    }

    @PostMapping("/start")
    public ResponseEntity<ExamSession> startExam(
            @RequestParam String accessCode,
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        return ResponseEntity.ok(examService.startExam(accessCode, userDetails.getUsername()));
    }

    @PostMapping("/{sessionId}/submit")
    public ResponseEntity<ExamSession> submitExam(
            @PathVariable Long sessionId
    ) {
        return ResponseEntity.ok(examService.submitExam(sessionId));
    }

    @GetMapping("/sessions/{sessionId}")
    public ResponseEntity<ExamSession> getSession(@PathVariable Long sessionId) {
        return ResponseEntity.ok(examService.getSessionById(sessionId));
    }

    @GetMapping("/{examId}/sessions")
    public ResponseEntity<List<ExamSession>> getExamSessions(@PathVariable Long examId) {
        return ResponseEntity.ok(examService.getSessionsByExamId(examId));
    }
}
