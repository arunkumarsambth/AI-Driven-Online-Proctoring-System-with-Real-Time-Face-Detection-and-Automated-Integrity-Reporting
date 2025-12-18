package com.proctoring.system.dto;

import com.proctoring.system.model.ViolationType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ViolationRequest {
    private Long sessionId;
    private ViolationType type;
    private String message;
    private String evidence; // Base64 or URL
}
