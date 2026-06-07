package br.com.fiap.defenseshield.infrastructure.persistence.mapper;

import br.com.fiap.defenseshield.domain.model.RiskAlert;
import br.com.fiap.defenseshield.infrastructure.persistence.entity.RiskAlertEntity;
import org.springframework.stereotype.Component;

@Component
public class RiskAlertPersistenceMapper {

    public RiskAlert toDomain(RiskAlertEntity entity) {
        return new RiskAlert(
                entity.getId(),
                entity.getTitle(),
                entity.getDescription(),
                entity.getRiskType(),
                entity.getSeverity(),
                entity.getLatitude(),
                entity.getLongitude(),
                entity.getSource(),
                entity.getStatus(),
                entity.getDetectedAt(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public RiskAlertEntity toEntity(RiskAlert alert) {
        RiskAlertEntity entity = new RiskAlertEntity();
        entity.setId(alert.getId());
        entity.setTitle(alert.getTitle());
        entity.setDescription(alert.getDescription());
        entity.setRiskType(alert.getRiskType());
        entity.setSeverity(alert.getSeverity());
        entity.setLatitude(alert.getLatitude());
        entity.setLongitude(alert.getLongitude());
        entity.setSource(alert.getSource());
        entity.setStatus(alert.getStatus());
        entity.setDetectedAt(alert.getDetectedAt());
        entity.setCreatedAt(alert.getCreatedAt());
        entity.setUpdatedAt(alert.getUpdatedAt());
        return entity;
    }
}
