package br.com.fiap.defenseshield.infrastructure.soap.endpoint;

import br.com.fiap.defenseshield.application.port.in.RiskAnalysisUseCase;
import br.com.fiap.defenseshield.domain.enums.RiskType;
import br.com.fiap.defenseshield.domain.enums.Severity;
import br.com.fiap.defenseshield.domain.exception.InvalidRequestException;
import br.com.fiap.defenseshield.domain.model.ProcessedRiskAnalysis;
import br.com.fiap.defenseshield.domain.model.RiskAnalysis;
import br.com.fiap.defenseshield.infrastructure.soap.model.GetRiskAnalysisRequest;
import br.com.fiap.defenseshield.infrastructure.soap.model.GetRiskAnalysisResponse;
import br.com.fiap.defenseshield.infrastructure.soap.model.ProcessRiskAlertRequest;
import br.com.fiap.defenseshield.infrastructure.soap.model.ProcessRiskAlertResponse;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.util.Locale;

@Endpoint
public class RiskAlertSoapEndpoint {

    public static final String NAMESPACE_URI = "http://fiap.com.br/defenseshield/risk-alerts";

    private final RiskAnalysisUseCase riskAnalysisUseCase;

    public RiskAlertSoapEndpoint(RiskAnalysisUseCase riskAnalysisUseCase) {
        this.riskAnalysisUseCase = riskAnalysisUseCase;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getRiskAnalysisRequest")
    @ResponsePayload
    public GetRiskAnalysisResponse getRiskAnalysis(@RequestPayload GetRiskAnalysisRequest request) {
        RiskAnalysis analysis = riskAnalysisUseCase.getRiskAnalysis(
                request.getAlertId(),
                parseEnum(request.getRiskType(), RiskType.class, "riskType"),
                parseEnum(request.getSeverity(), Severity.class, "severity")
        );

        GetRiskAnalysisResponse response = new GetRiskAnalysisResponse();
        response.setAlertId(analysis.alertId());
        response.setRiskScore(analysis.riskScore());
        response.setRecommendation(analysis.recommendation());
        response.setPriorityLevel(analysis.priorityLevel());
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "processRiskAlertRequest")
    @ResponsePayload
    public ProcessRiskAlertResponse processRiskAlert(@RequestPayload ProcessRiskAlertRequest request) {
        ProcessedRiskAnalysis analysis = riskAnalysisUseCase.processRiskAlert(
                request.getTitle(),
                parseEnum(request.getRiskType(), RiskType.class, "riskType"),
                parseEnum(request.getSeverity(), Severity.class, "severity"),
                request.getLatitude(),
                request.getLongitude()
        );

        ProcessRiskAlertResponse response = new ProcessRiskAlertResponse();
        response.setRiskScore(analysis.riskScore());
        response.setRecommendation(analysis.recommendation());
        response.setPriorityLevel(analysis.priorityLevel());
        response.setProcessedAt(analysis.processedAt().toString());
        return response;
    }

    private <E extends Enum<E>> E parseEnum(String value, Class<E> enumType, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new InvalidRequestException(fieldName + " is required");
        }
        try {
            return Enum.valueOf(enumType, value.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException exception) {
            throw new InvalidRequestException("Invalid " + fieldName + ": " + value);
        }
    }
}
