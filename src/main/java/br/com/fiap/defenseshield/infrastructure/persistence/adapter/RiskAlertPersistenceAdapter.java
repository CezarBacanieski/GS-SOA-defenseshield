package br.com.fiap.defenseshield.infrastructure.persistence.adapter;

import br.com.fiap.defenseshield.application.port.out.RiskAlertPersistencePort;
import br.com.fiap.defenseshield.domain.enums.AlertStatus;
import br.com.fiap.defenseshield.domain.enums.Severity;
import br.com.fiap.defenseshield.domain.model.RiskAlert;
import br.com.fiap.defenseshield.infrastructure.persistence.mapper.RiskAlertPersistenceMapper;
import br.com.fiap.defenseshield.infrastructure.persistence.repository.SpringDataRiskAlertRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class RiskAlertPersistenceAdapter implements RiskAlertPersistencePort {

    private final SpringDataRiskAlertRepository repository;
    private final RiskAlertPersistenceMapper mapper;

    public RiskAlertPersistenceAdapter(SpringDataRiskAlertRepository repository, RiskAlertPersistenceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public RiskAlert save(RiskAlert alert) {
        return mapper.toDomain(repository.save(mapper.toEntity(alert)));
    }

    @Override
    public Optional<RiskAlert> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<RiskAlert> findAll() {
        return repository.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<RiskAlert> findBySeverity(Severity severity) {
        return repository.findBySeverity(severity).stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<RiskAlert> findByStatus(AlertStatus status) {
        return repository.findByStatus(status).stream().map(mapper::toDomain).toList();
    }

    @Override
    public boolean existsById(Long id) {
        return repository.existsById(id);
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
