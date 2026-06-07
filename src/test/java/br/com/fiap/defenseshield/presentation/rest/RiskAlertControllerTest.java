package br.com.fiap.defenseshield.presentation.rest;

import br.com.fiap.defenseshield.application.dto.RiskAlertRequest;
import br.com.fiap.defenseshield.application.dto.RiskAlertResponse;
import br.com.fiap.defenseshield.application.port.in.RiskAlertUseCase;
import br.com.fiap.defenseshield.domain.enums.AlertStatus;
import br.com.fiap.defenseshield.domain.enums.RiskType;
import br.com.fiap.defenseshield.domain.enums.Severity;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(RiskAlertController.class)
class RiskAlertControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private RiskAlertUseCase riskAlertUseCase;

    @Test
    void shouldCreateRiskAlert() throws Exception {
        LocalDateTime detectedAt = LocalDateTime.of(2026, 6, 1, 10, 0);
        RiskAlertRequest request = new RiskAlertRequest(
                "Flood risk",
                "River level is increasing near the monitored region.",
                RiskType.FLOOD,
                Severity.MEDIUM,
                -23.5,
                -46.6,
                "IoT River Gauge SP-02",
                detectedAt
        );
        RiskAlertResponse response = new RiskAlertResponse(
                1L,
                request.title(),
                request.description(),
                request.riskType(),
                request.severity(),
                request.latitude(),
                request.longitude(),
                request.source(),
                AlertStatus.OPEN,
                request.detectedAt(),
                LocalDateTime.of(2026, 6, 1, 11, 0),
                LocalDateTime.of(2026, 6, 1, 11, 0)
        );

        when(riskAlertUseCase.create(any(RiskAlertRequest.class))).thenReturn(response);

        mockMvc.perform(post("/api/risk-alerts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "http://localhost/api/risk-alerts/1"))
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.status").value("OPEN"))
                .andExpect(jsonPath("$.severity").value("MEDIUM"));
    }
}
