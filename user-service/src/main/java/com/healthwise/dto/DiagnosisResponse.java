package com.healthwise.dto;

import lombok.Data;
import java.util.List;

@Data
public class DiagnosisResponse {
    private String requestId;
    private String status;
    private DiagnosisResult diagnosis;

    @Data
    public static class DiagnosisResult {
        private String condition;
        private double probability;
        private List<String> recommendations;
    }
}