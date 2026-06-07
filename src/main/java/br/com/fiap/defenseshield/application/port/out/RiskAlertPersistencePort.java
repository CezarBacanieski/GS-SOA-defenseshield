package br.com.fiap.defenseshield.application.port.out;

import br.com.fiap.defenseshield.domain.enums.AlertStatus;
import br.com.fiap.defenseshield.domain.enums.Severity;
import br.com.fiap.defenseshield.domain.model.RiskAlert;

import java.util.List;
import java.util.Optional;

public interface RiskAlertPersistencePort {

    RiskAlert save(RiskAlert alert);

    Optional<RiskAlert> findById(Long id);

    List<RiskAlert> findAll();

    List<RiskAlert> findBySeverity(Severity severity);

    List<RiskAlert> findByStatus(AlertStatus status);

    boolean existsById(Long id);

    void deleteById(Long id);
}
