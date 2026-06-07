package br.com.fiap.defenseshield.application.port.in;

import br.com.fiap.defenseshield.application.dto.RiskAlertRequest;
import br.com.fiap.defenseshield.application.dto.RiskAlertResponse;
import br.com.fiap.defenseshield.application.dto.RiskSoapProcessingResponse;
import br.com.fiap.defenseshield.domain.enums.AlertStatus;
import br.com.fiap.defenseshield.domain.enums.Severity;

import java.util.List;

public interface RiskAlertUseCase {

    List<RiskAlertResponse> findAll();

    RiskAlertResponse findById(Long id);

    RiskAlertResponse create(RiskAlertRequest request);

    RiskAlertResponse update(Long id, RiskAlertRequest request);

    void delete(Long id);

    List<RiskAlertResponse> findBySeverity(Severity severity);

    List<RiskAlertResponse> findByStatus(AlertStatus status);

    RiskAlertResponse resolve(Long id);

    RiskSoapProcessingResponse processWithSoap(Long id);
}
