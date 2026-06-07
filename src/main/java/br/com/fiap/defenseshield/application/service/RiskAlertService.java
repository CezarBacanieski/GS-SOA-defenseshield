package br.com.fiap.defenseshield.application.service;

import br.com.fiap.defenseshield.application.dto.RiskAlertRequest;
import br.com.fiap.defenseshield.application.dto.RiskAlertResponse;
import br.com.fiap.defenseshield.application.dto.RiskSoapProcessingResponse;
import br.com.fiap.defenseshield.application.port.in.RiskAlertUseCase;
import br.com.fiap.defenseshield.application.port.out.RiskAlertPersistencePort;
import br.com.fiap.defenseshield.application.port.out.RiskSoapAnalysisPort;
import br.com.fiap.defenseshield.domain.enums.AlertStatus;
import br.com.fiap.defenseshield.domain.enums.Severity;
import br.com.fiap.defenseshield.domain.exception.ResourceNotFoundException;
import br.com.fiap.defenseshield.domain.model.ProcessedRiskAnalysis;
import br.com.fiap.defenseshield.domain.model.RiskAlert;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RiskAlertService implements RiskAlertUseCase {

    private final RiskAlertPersistencePort persistencePort;
    private final RiskSoapAnalysisPort soapAnalysisPort;

    public RiskAlertService(RiskAlertPersistencePort persistencePort, RiskSoapAnalysisPort soapAnalysisPort) {
        this.persistencePort = persistencePort;
        this.soapAnalysisPort = soapAnalysisPort;
    }

    @Override
    @Transactional(readOnly = true)
    public List<RiskAlertResponse> findAll() {
        return persistencePort.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public RiskAlertResponse findById(Long id) {
        return toResponse(findAlert(id));
    }

    @Override
    @Transactional
    public RiskAlertResponse create(RiskAlertRequest request) {
        RiskAlert alert = RiskAlert.create(
                request.title(),
                request.description(),
                request.riskType(),
                request.severity(),
                request.latitude(),
                request.longitude(),
                request.source(),
                request.detectedAt()
        );
        return toResponse(persistencePort.save(alert));
    }

    @Override
    @Transactional
    public RiskAlertResponse update(Long id, RiskAlertRequest request) {
        RiskAlert alert = findAlert(id);
        alert.updateDetails(
                request.title(),
                request.description(),
                request.riskType(),
                request.severity(),
                request.latitude(),
                request.longitude(),
                request.source(),
                request.detectedAt()
        );
        return toResponse(persistencePort.save(alert));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!persistencePort.existsById(id)) {
            throw new ResourceNotFoundException("Risk alert not found with id: " + id);
        }
        persistencePort.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RiskAlertResponse> findBySeverity(Severity severity) {
        return persistencePort.findBySeverity(severity).stream().map(this::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<RiskAlertResponse> findByStatus(AlertStatus status) {
        return persistencePort.findByStatus(status).stream().map(this::toResponse).toList();
    }

    @Override
    @Transactional
    public RiskAlertResponse resolve(Long id) {
        RiskAlert alert = findAlert(id);
        alert.resolve();
        return toResponse(persistencePort.save(alert));
    }

    @Override
    @Transactional(readOnly = true)
    public RiskSoapProcessingResponse processWithSoap(Long id) {
        RiskAlert alert = findAlert(id);
        ProcessedRiskAnalysis analysis = soapAnalysisPort.process(alert);
        return new RiskSoapProcessingResponse(
                toResponse(alert),
                analysis.riskScore(),
                analysis.recommendation(),
                analysis.priorityLevel(),
                analysis.processedAt()
        );
    }

    private RiskAlert findAlert(Long id) {
        return persistencePort.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Risk alert not found with id: " + id));
    }

    private RiskAlertResponse toResponse(RiskAlert alert) {
        return new RiskAlertResponse(
                alert.getId(),
                alert.getTitle(),
                alert.getDescription(),
                alert.getRiskType(),
                alert.getSeverity(),
                alert.getLatitude(),
                alert.getLongitude(),
                alert.getSource(),
                alert.getStatus(),
                alert.getDetectedAt(),
                alert.getCreatedAt(),
                alert.getUpdatedAt()
        );
    }
}
