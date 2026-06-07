package br.com.fiap.defenseshield.application.dto;

import br.com.fiap.defenseshield.domain.enums.AlertStatus;
import br.com.fiap.defenseshield.domain.enums.RiskType;
import br.com.fiap.defenseshield.domain.enums.Severity;

import java.time.LocalDateTime;

public record RiskAlertResponse(
        Long id,
        String title,
        String description,
        RiskType riskType,
        Severity severity,
        Double latitude,
        Double longitude,
        String source,
        AlertStatus status,
        LocalDateTime detectedAt,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
