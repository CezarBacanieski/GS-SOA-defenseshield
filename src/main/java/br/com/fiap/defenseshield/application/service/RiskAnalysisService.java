package br.com.fiap.defenseshield.application.service;

import br.com.fiap.defenseshield.application.port.in.RiskAnalysisUseCase;
import br.com.fiap.defenseshield.domain.enums.RiskType;
import br.com.fiap.defenseshield.domain.enums.Severity;
import br.com.fiap.defenseshield.domain.model.ProcessedRiskAnalysis;
import br.com.fiap.defenseshield.domain.model.RiskAnalysis;
import br.com.fiap.defenseshield.domain.model.RiskRecommendationFactory;
import br.com.fiap.defenseshield.domain.model.RiskRecommendationStrategy;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Objects;

@Service
public class RiskAnalysisService implements RiskAnalysisUseCase {

    private final RiskRecommendationFactory recommendationFactory;

    public RiskAnalysisService(RiskRecommendationFactory recommendationFactory) {
        this.recommendationFactory = recommendationFactory;
    }

    @Override
    public RiskAnalysis getRiskAnalysis(Long alertId, RiskType riskType, Severity severity) {
        Objects.requireNonNull(alertId, "alertId is required");
        Objects.requireNonNull(riskType, "riskType is required");
        RiskRecommendationStrategy strategy = recommendationFactory.getStrategy(Objects.requireNonNull(severity, "severity is required"));
        return strategy.analyze(alertId);
    }

    @Override
    public ProcessedRiskAnalysis processRiskAlert(String title, RiskType riskType, Severity severity, Double latitude, Double longitude) {
        Objects.requireNonNull(title, "title is required");
        Objects.requireNonNull(riskType, "riskType is required");
        Objects.requireNonNull(latitude, "latitude is required");
        Objects.requireNonNull(longitude, "longitude is required");
        RiskRecommendationStrategy strategy = recommendationFactory.getStrategy(Objects.requireNonNull(severity, "severity is required"));
        return new ProcessedRiskAnalysis(
                strategy.riskScore(),
                strategy.recommendation(),
                strategy.priorityLevel(),
                LocalDateTime.now()
        );
    }
}
