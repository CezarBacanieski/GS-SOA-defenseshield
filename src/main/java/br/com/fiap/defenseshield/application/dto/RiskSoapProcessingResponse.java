package br.com.fiap.defenseshield.application.dto;

import java.time.LocalDateTime;

public record RiskSoapProcessingResponse(
        RiskAlertResponse alert,
        int riskScore,
        String recommendation,
        String priorityLevel,
        LocalDateTime processedAt
) {
}
