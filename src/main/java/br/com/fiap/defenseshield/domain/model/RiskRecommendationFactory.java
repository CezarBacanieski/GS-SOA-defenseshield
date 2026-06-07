package br.com.fiap.defenseshield.domain.model;

import br.com.fiap.defenseshield.domain.enums.Severity;
import br.com.fiap.defenseshield.domain.exception.InvalidRequestException;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class RiskRecommendationFactory {

    private final Map<Severity, RiskRecommendationStrategy> strategies = new EnumMap<>(Severity.class);

    public RiskRecommendationFactory(List<RiskRecommendationStrategy> strategies) {
        strategies.forEach(strategy -> this.strategies.put(strategy.supportedSeverity(), strategy));
    }

    public RiskRecommendationStrategy getStrategy(Severity severity) {
        RiskRecommendationStrategy strategy = strategies.get(severity);
        if (strategy == null) {
            throw new InvalidRequestException("No recommendation strategy found for severity: " + severity);
        }
        return strategy;
    }
}
