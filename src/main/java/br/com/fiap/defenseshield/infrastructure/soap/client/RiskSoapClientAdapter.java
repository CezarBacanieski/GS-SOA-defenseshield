package br.com.fiap.defenseshield.infrastructure.soap.client;

import br.com.fiap.defenseshield.application.port.out.RiskSoapAnalysisPort;
import br.com.fiap.defenseshield.domain.exception.IntegrationException;
import br.com.fiap.defenseshield.domain.model.ProcessedRiskAnalysis;
import br.com.fiap.defenseshield.domain.model.RiskAlert;
import br.com.fiap.defenseshield.infrastructure.soap.model.ProcessRiskAlertRequest;
import br.com.fiap.defenseshield.infrastructure.soap.model.ProcessRiskAlertResponse;
import org.springframework.stereotype.Component;
import org.springframework.ws.client.WebServiceIOException;
import org.springframework.ws.client.core.WebServiceTemplate;

import java.time.LocalDateTime;

@Component
public class RiskSoapClientAdapter implements RiskSoapAnalysisPort {

    private final WebServiceTemplate webServiceTemplate;

    public RiskSoapClientAdapter(WebServiceTemplate webServiceTemplate) {
        this.webServiceTemplate = webServiceTemplate;
    }

    @Override
    public ProcessedRiskAnalysis process(RiskAlert alert) {
        ProcessRiskAlertRequest request = new ProcessRiskAlertRequest();
        request.setTitle(alert.getTitle());
        request.setRiskType(alert.getRiskType().name());
        request.setSeverity(alert.getSeverity().name());
        request.setLatitude(alert.getLatitude());
        request.setLongitude(alert.getLongitude());

        try {
            Object response = webServiceTemplate.marshalSendAndReceive(request);
            if (!(response instanceof ProcessRiskAlertResponse soapResponse)) {
                throw new IntegrationException("Unexpected SOAP response type");
            }
            return new ProcessedRiskAnalysis(
                    soapResponse.getRiskScore(),
                    soapResponse.getRecommendation(),
                    soapResponse.getPriorityLevel(),
                    LocalDateTime.parse(soapResponse.getProcessedAt())
            );
        } catch (WebServiceIOException exception) {
            throw new IntegrationException("SOAP service is unavailable", exception);
        }
    }
}
