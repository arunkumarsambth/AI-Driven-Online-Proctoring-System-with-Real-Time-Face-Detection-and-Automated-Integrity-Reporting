package com.proctoring.system.controller;

import com.proctoring.system.dto.ViolationRequest;
import com.proctoring.system.model.ViolationLog;
import com.proctoring.system.service.ProctoringService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ProctoringController {

    private final ProctoringService proctoringService;

    // WebSocket Endpoint
    // Client sends to: /app/violation
    @MessageMapping("/violation")
    public void receiveViolation(@Payload ViolationRequest request) {
        proctoringService.logViolation(request);
    }

    // REST Endpoint to fetch manually
    @GetMapping("/api/violations/{sessionId}")
    public ResponseEntity<List<ViolationLog>> getViolations(@PathVariable Long sessionId) {
        return ResponseEntity.ok(proctoringService.getSessionViolations(sessionId));
    }
}
