package com.healthwise.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserDiagnosisResponse {
    private String userId;
    private String status;
    private DiagnosisResponse.DiagnosisResult diagnosis;
}