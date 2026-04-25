package com.healthwise.controller;

import com.healthwise.dto.DiagnosisRequest;
import com.healthwise.dto.DiagnosisResponse;
import com.healthwise.service.DiagnosisService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/diagnose")
@RequiredArgsConstructor
public class AiController {

    private final DiagnosisService diagnosisService;

    @PostMapping
    public DiagnosisResponse diagnose(@RequestBody DiagnosisRequest request) {
        String requestId = UUID.randomUUID().toString();
        return diagnosisService.analyze(request, requestId);
    }
}