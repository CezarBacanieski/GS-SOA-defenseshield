package br.com.fiap.defenseshield.domain.model;

import br.com.fiap.defenseshield.domain.enums.Severity;

public class LowRiskRecommendationStrategy implements RiskRecommendationStrategy {

    @Override
    public Severity supportedSeverity() {
        return Severity.LOW;
    }

    @Override
    public int riskScore() {
        return 25;
    }

    @Override
    public String recommendation() {
        return "Monitoramento periódico recomendado.";
    }

    @Override
    public String priorityLevel() {
        return "NORMAL";
    }
}
