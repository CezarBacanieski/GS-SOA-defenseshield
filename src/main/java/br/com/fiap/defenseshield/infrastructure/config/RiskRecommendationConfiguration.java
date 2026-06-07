package br.com.fiap.defenseshield.infrastructure.config;

import br.com.fiap.defenseshield.domain.model.CriticalRiskRecommendationStrategy;
import br.com.fiap.defenseshield.domain.model.HighRiskRecommendationStrategy;
import br.com.fiap.defenseshield.domain.model.LowRiskRecommendationStrategy;
import br.com.fiap.defenseshield.domain.model.MediumRiskRecommendationStrategy;
import br.com.fiap.defenseshield.domain.model.RiskRecommendationFactory;
import br.com.fiap.defenseshield.domain.model.RiskRecommendationStrategy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class RiskRecommendationConfiguration {

    @Bean
    RiskRecommendationFactory riskRecommendationFactory() {
        List<RiskRecommendationStrategy> strategies = List.of(
                new LowRiskRecommendationStrategy(),
                new MediumRiskRecommendationStrategy(),
                new HighRiskRecommendationStrategy(),
                new CriticalRiskRecommendationStrategy()
        );
        return new RiskRecommendationFactory(strategies);
    }
}
