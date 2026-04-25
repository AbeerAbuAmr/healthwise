package com.healthwise.client;

import com.healthwise.dto.DiagnosisRequest;
import com.healthwise.dto.DiagnosisResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "AI-SERVICE")
public interface AiServiceClient {

    @PostMapping("/api/diagnose")
    DiagnosisResponse diagnose(@RequestBody DiagnosisRequest request);
}