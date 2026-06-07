package br.com.fiap.defenseshield.domain.model;

import br.com.fiap.defenseshield.domain.enums.Severity;

public class CriticalRiskRecommendationStrategy implements RiskRecommendationStrategy {

    @Override
    public Severity supportedSeverity() {
        return Severity.CRITICAL;
    }

    @Override
    public int riskScore() {
        return 100;
    }

    @Override
    public String recommendation() {
        return "Acionar resposta imediata, monitoramento contínuo e comunicação com autoridades responsáveis.";
    }

    @Override
    public String priorityLevel() {
        return "EMERGENCY";
    }
}
