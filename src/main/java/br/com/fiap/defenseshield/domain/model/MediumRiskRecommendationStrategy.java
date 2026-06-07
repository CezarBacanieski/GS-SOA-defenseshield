package br.com.fiap.defenseshield.domain.model;

import br.com.fiap.defenseshield.domain.enums.Severity;

public class MediumRiskRecommendationStrategy implements RiskRecommendationStrategy {

    @Override
    public Severity supportedSeverity() {
        return Severity.MEDIUM;
    }

    @Override
    public int riskScore() {
        return 50;
    }

    @Override
    public String recommendation() {
        return "Acompanhar evolução do evento e manter equipe em alerta.";
    }

    @Override
    public String priorityLevel() {
        return "ATTENTION";
    }
}
