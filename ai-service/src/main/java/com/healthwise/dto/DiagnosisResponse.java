package com.healthwise.dto;

import lombok.Data;
import lombok.Builder;
import java.util.List;

@Data
@Builder
public class DiagnosisResponse {
    private String requestId;
    private String status;
    private DiagnosisResult diagnosis;

    @Data
    @Builder
    public static class DiagnosisResult {
        private String condition;
        private double probability;
        private List<String> recommendations;
    }
}