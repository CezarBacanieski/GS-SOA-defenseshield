package br.com.fiap.defenseshield.domain.model;

import java.time.LocalDateTime;

public record ProcessedRiskAnalysis(
        int riskScore,
        String recommendation,
        String priorityLevel,
        LocalDateTime processedAt
) {
}
