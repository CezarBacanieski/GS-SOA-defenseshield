package br.com.fiap.defenseshield.application.port.in;

import br.com.fiap.defenseshield.domain.enums.RiskType;
import br.com.fiap.defenseshield.domain.enums.Severity;
import br.com.fiap.defenseshield.domain.model.ProcessedRiskAnalysis;
import br.com.fiap.defenseshield.domain.model.RiskAnalysis;

public interface RiskAnalysisUseCase {

    RiskAnalysis getRiskAnalysis(Long alertId, RiskType riskType, Severity severity);

    ProcessedRiskAnalysis processRiskAlert(String title, RiskType riskType, Severity severity, Double latitude, Double longitude);
}
