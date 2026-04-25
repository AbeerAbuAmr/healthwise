package com.healthwise.controller;

import com.healthwise.client.AiServiceClient;
import com.healthwise.dto.DiagnosisRequest;
import com.healthwise.dto.DiagnosisResponse;
import com.healthwise.dto.UserDiagnosisResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final AiServiceClient aiServiceClient;

    @PostMapping("/{userId}/diagnose")
    public UserDiagnosisResponse diagnoseUser(
            @PathVariable String userId,
            @RequestBody DiagnosisRequest request) {

        DiagnosisResponse aiResponse = aiServiceClient.diagnose(request);

        return UserDiagnosisResponse.builder()
                .userId(userId)
                .status(aiResponse.getStatus())
                .diagnosis(aiResponse.getDiagnosis())
                .build();
    }
}