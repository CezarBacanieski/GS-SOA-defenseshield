package br.com.fiap.defenseshield.presentation.rest;

import br.com.fiap.defenseshield.application.dto.RiskAlertRequest;
import br.com.fiap.defenseshield.application.dto.RiskAlertResponse;
import br.com.fiap.defenseshield.application.dto.RiskSoapProcessingResponse;
import br.com.fiap.defenseshield.application.port.in.RiskAlertUseCase;
import br.com.fiap.defenseshield.domain.enums.AlertStatus;
import br.com.fiap.defenseshield.domain.enums.Severity;
import br.com.fiap.defenseshield.domain.exception.InvalidRequestException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Locale;

@RestController
@RequestMapping("/api/risk-alerts")
@Tag(name = "Risk Alerts", description = "CRUD, filtros e processamento SOAP de alertas de risco orbital.")
public class RiskAlertController {

    private final RiskAlertUseCase riskAlertUseCase;

    public RiskAlertController(RiskAlertUseCase riskAlertUseCase) {
        this.riskAlertUseCase = riskAlertUseCase;
    }

    @GetMapping
    @Operation(summary = "Listar alertas", description = "Retorna todos os alertas de risco cadastrados no H2.")
    public ResponseEntity<List<RiskAlertResponse>> findAll() {
        return ResponseEntity.ok(riskAlertUseCase.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar alerta por ID", description = "Retorna um alerta especifico pelo identificador.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Alerta encontrado"),
            @ApiResponse(responseCode = "404", description = "Alerta nao encontrado")
    })
    public ResponseEntity<RiskAlertResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(riskAlertUseCase.findById(id));
    }

    @PostMapping
    @Operation(summary = "Criar alerta", description = "Cadastra um novo alerta de risco com status inicial OPEN.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Alerta criado"),
            @ApiResponse(responseCode = "400", description = "Dados invalidos")
    })
    public ResponseEntity<RiskAlertResponse> create(@Valid @RequestBody RiskAlertRequest request) {
        RiskAlertResponse response = riskAlertUseCase.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar alerta", description = "Atualiza os dados principais de um alerta existente.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Alerta atualizado"),
            @ApiResponse(responseCode = "400", description = "Dados invalidos"),
            @ApiResponse(responseCode = "404", description = "Alerta nao encontrado")
    })
    public ResponseEntity<RiskAlertResponse> update(@PathVariable Long id, @Valid @RequestBody RiskAlertRequest request) {
        return ResponseEntity.ok(riskAlertUseCase.update(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remover alerta", description = "Remove um alerta cadastrado.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Alerta removido"),
            @ApiResponse(responseCode = "404", description = "Alerta nao encontrado")
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        riskAlertUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/severity/{severity}")
    @Operation(summary = "Filtrar por severidade", description = "Retorna alertas pela severidade: LOW, MEDIUM, HIGH ou CRITICAL.")
    public ResponseEntity<List<RiskAlertResponse>> findBySeverity(@PathVariable String severity) {
        return ResponseEntity.ok(riskAlertUseCase.findBySeverity(parseEnum(severity, Severity.class, "severity")));
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Filtrar por status", description = "Retorna alertas pelo status: OPEN, IN_ANALYSIS ou RESOLVED.")
    public ResponseEntity<List<RiskAlertResponse>> findByStatus(@PathVariable String status) {
        return ResponseEntity.ok(riskAlertUseCase.findByStatus(parseEnum(status, AlertStatus.class, "status")));
    }

    @PatchMapping("/{id}/resolve")
    @Operation(summary = "Resolver alerta", description = "Marca o alerta como RESOLVED.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Alerta resolvido"),
            @ApiResponse(responseCode = "404", description = "Alerta nao encontrado")
    })
    public ResponseEntity<RiskAlertResponse> resolve(@PathVariable Long id) {
        return ResponseEntity.ok(riskAlertUseCase.resolve(id));
    }

    @PostMapping("/{id}/process-soap")
    @Operation(
            summary = "Processar alerta via SOAP",
            description = "Busca o alerta no banco, chama o Web Service SOAP interno e retorna score, recomendacao, prioridade e data de processamento."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Alerta processado pelo SOAP"),
            @ApiResponse(responseCode = "404", description = "Alerta nao encontrado"),
            @ApiResponse(responseCode = "503", description = "Servico SOAP indisponivel")
    })
    public ResponseEntity<RiskSoapProcessingResponse> processWithSoap(@PathVariable Long id) {
        return ResponseEntity.ok(riskAlertUseCase.processWithSoap(id));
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
