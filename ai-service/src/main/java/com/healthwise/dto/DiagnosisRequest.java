package com.healthwise.dto;

import lombok.Data;
import java.util.List;

@Data
public class DiagnosisRequest {
    private String userId;
    private List<Symptom> symptoms;

    @Data
    public static class Symptom {
        private String symptom;
        private int severity;
        private int durationDays;
    }
}