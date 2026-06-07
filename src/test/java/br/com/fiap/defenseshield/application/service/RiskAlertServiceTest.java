package br.com.fiap.defenseshield.application.service;

import br.com.fiap.defenseshield.application.dto.RiskAlertRequest;
import br.com.fiap.defenseshield.application.dto.RiskAlertResponse;
import br.com.fiap.defenseshield.application.port.out.RiskAlertPersistencePort;
import br.com.fiap.defenseshield.application.port.out.RiskSoapAnalysisPort;
import br.com.fiap.defenseshield.domain.enums.AlertStatus;
import br.com.fiap.defenseshield.domain.enums.RiskType;
import br.com.fiap.defenseshield.domain.enums.Severity;
import br.com.fiap.defenseshield.domain.model.RiskAlert;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RiskAlertServiceTest {

    @Mock
    private RiskAlertPersistencePort persistencePort;

    @Mock
    private RiskSoapAnalysisPort soapAnalysisPort;

    private RiskAlertService service;

    @BeforeEach
    void setUp() {
        service = new RiskAlertService(persistencePort, soapAnalysisPort);
    }

    @Test
    void shouldCreateRiskAlertWithOpenStatus() {
        LocalDateTime detectedAt = LocalDateTime.of(2026, 6, 1, 10, 0);
        RiskAlertRequest request = new RiskAlertRequest(
                "Fire near reserve",
                "Satellite detected heat spots near protected area.",
                RiskType.FIRE,
                Severity.HIGH,
                -15.7,
                -47.9,
                "Orbital Sensor A1",
                detectedAt
        );

        when(persistencePort.save(any(RiskAlert.class))).thenAnswer(invocation -> {
            RiskAlert alert = invocation.getArgument(0);
            return new RiskAlert(
                    1L,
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
        });

        RiskAlertResponse response = service.create(request);

        assertThat(response.id()).isEqualTo(1L);
        assertThat(response.status()).isEqualTo(AlertStatus.OPEN);
        assertThat(response.severity()).isEqualTo(Severity.HIGH);
        assertThat(response.detectedAt()).isEqualTo(detectedAt);
        verify(persistencePort).save(any(RiskAlert.class));
    }
}
