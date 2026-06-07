package br.com.fiap.defenseshield.application.port.out;

import br.com.fiap.defenseshield.domain.model.ProcessedRiskAnalysis;
import br.com.fiap.defenseshield.domain.model.RiskAlert;

public interface RiskSoapAnalysisPort {

    ProcessedRiskAnalysis process(RiskAlert alert);
}
