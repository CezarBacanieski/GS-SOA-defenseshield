package br.com.fiap.defenseshield.domain.model;

import br.com.fiap.defenseshield.domain.enums.Severity;

public class HighRiskRecommendationStrategy implements RiskRecommendationStrategy {

    @Override
    public Severity supportedSeverity() {
        return Severity.HIGH;
    }

    @Override
    public int riskScore() {
        return 75;
    }

    @Override
    public String recommendation() {
        return "Acionar equipe técnica e intensificar monitoramento por satélite.";
    }

    @Override
    public String priorityLevel() {
        return "URGENT";
    }
}
