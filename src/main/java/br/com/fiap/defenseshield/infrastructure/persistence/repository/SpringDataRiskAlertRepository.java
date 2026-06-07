package br.com.fiap.defenseshield.infrastructure.persistence.repository;

import br.com.fiap.defenseshield.domain.enums.AlertStatus;
import br.com.fiap.defenseshield.domain.enums.Severity;
import br.com.fiap.defenseshield.infrastructure.persistence.entity.RiskAlertEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SpringDataRiskAlertRepository extends JpaRepository<RiskAlertEntity, Long> {

    List<RiskAlertEntity> findBySeverity(Severity severity);

    List<RiskAlertEntity> findByStatus(AlertStatus status);
}
