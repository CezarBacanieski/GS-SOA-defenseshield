package br.com.fiap.defenseshield.application.service;

import br.com.fiap.defenseshield.domain.enums.RiskType;
import br.com.fiap.defenseshield.domain.enums.Severity;
import br.com.fiap.defenseshield.domain.model.CriticalRiskRecommendationStrategy;
import br.com.fiap.defenseshield.domain.model.HighRiskRecommendationStrategy;
import br.com.fiap.defenseshield.domain.model.LowRiskRecommendationStrategy;
import br.com.fiap.defenseshield.domain.model.MediumRiskRecommendationStrategy;
import br.com.fiap.defenseshield.domain.model.ProcessedRiskAnalysis;
import br.com.fiap.defenseshield.domain.model.RiskAnalysis;
import br.com.fiap.defenseshield.domain.model.RiskRecommendationFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RiskAnalysisServiceTest {

    private RiskAnalysisService service;

    @BeforeEach
    void setUp() {
        RiskRecommendationFactory factory = new RiskRecommendationFactory(List.of(
                new LowRiskRecommendationStrategy(),
                new MediumRiskRecommendationStrategy(),
                new HighRiskRecommendationStrategy(),
                new CriticalRiskRecommendationStrategy()
        ));
        service = new RiskAnalysisService(factory);
    }

    @Test
    void shouldReturnCriticalRecommendationStrategyResult() {
        RiskAnalysis analysis = service.getRiskAnalysis(10L, RiskType.FLOOD, Severity.CRITICAL);

        assertThat(analysis.alertId()).isEqualTo(10L);
        assertThat(analysis.riskScore()).isEqualTo(100);
        assertThat(analysis.priorityLevel()).isEqualTo("EMERGENCY");
        assertThat(analysis.recommendation()).contains("resposta imediata");
    }

    @Test
    void shouldProcessRiskAlertForSoapFlow() {
        ProcessedRiskAnalysis analysis = service.processRiskAlert(
                "Infrastructure issue",
                RiskType.INFRASTRUCTURE_FAILURE,
                Severity.HIGH,
                -22.9,
                -43.1
        );

        assertThat(analysis.riskScore()).isEqualTo(75);
        assertThat(analysis.priorityLevel()).isEqualTo("URGENT");
        assertThat(analysis.processedAt()).isNotNull();
    }
}
