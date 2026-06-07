package br.com.fiap.defenseshield.domain.model;

public record RiskAnalysis(
        Long alertId,
        int riskScore,
        String recommendation,
        String priorityLevel
) {
}
