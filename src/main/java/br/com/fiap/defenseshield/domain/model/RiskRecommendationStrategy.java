package br.com.fiap.defenseshield.domain.model;

import br.com.fiap.defenseshield.domain.enums.Severity;

public interface RiskRecommendationStrategy {

    Severity supportedSeverity();

    int riskScore();

    String recommendation();

    String priorityLevel();

    default RiskAnalysis analyze(Long alertId) {
        return new RiskAnalysis(alertId, riskScore(), recommendation(), priorityLevel());
    }
}
