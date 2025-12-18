package com.proctoring.system.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "violation_logs")
public class ViolationLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "session_id")
    private ExamSession session;

    @Enumerated(EnumType.STRING)
    private ViolationType violationType;

    private LocalDateTime timestamp;

    private String message;
    
    // Optional: Screenshot URL or Base64 data if we were implementing image capture
    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String evidence; 
}
