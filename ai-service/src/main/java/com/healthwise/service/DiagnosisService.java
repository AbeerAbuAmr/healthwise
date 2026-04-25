package com.healthwise.service;

import com.healthwise.dto.DiagnosisRequest;
import com.healthwise.dto.DiagnosisResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DiagnosisService {

    public DiagnosisResponse analyze(DiagnosisRequest request, String requestId) {
        String condition = determineCondition(request);
        double probability = calculateProbability(request);
        List<String> recommendations = getRecommendations(condition);

        return DiagnosisResponse.builder()
                .requestId(requestId)
                .status("COMPLETED")
                .diagnosis(DiagnosisResponse.DiagnosisResult.builder()
                        .condition(condition)
                        .probability(probability)
                        .recommendations(recommendations)
                        .build())
                .build();
    }

    private String determineCondition(DiagnosisRequest request) {
        boolean hasFever = request.getSymptoms().stream()
                .anyMatch(s -> s.getSymptom().toLowerCase().contains("fever"));
        boolean hasCough = request.getSymptoms().stream()
                .anyMatch(s -> s.getSymptom().toLowerCase().contains("cough"));

        if (hasFever && hasCough) return "Common Cold / Flu";
        if (hasFever) return "Fever - Monitor temperature";
        if (hasCough) return "Respiratory Infection";
        return "General checkup recommended";
    }

    private double calculateProbability(DiagnosisRequest request) {
        long highSeveritySymptoms = request.getSymptoms().stream()
                .filter(s -> s.getSeverity() > 7)
                .count();
        return 0.7 + (highSeveritySymptoms * 0.05);
    }

    private List<String> getRecommendations(String condition) {
        return switch (condition) {
            case "Common Cold / Flu" -> List.of("Rest for 2-3 days", "Stay hydrated", "Consult doctor if fever > 102°F");
            case "Fever - Monitor temperature" -> List.of("Take paracetamol if needed", "Monitor every 4 hours");
            case "Respiratory Infection" -> List.of("Use steam inhalation", "Avoid cold drinks");
            default -> List.of("Maintain healthy lifestyle", "Regular exercise");
        };
    }
}