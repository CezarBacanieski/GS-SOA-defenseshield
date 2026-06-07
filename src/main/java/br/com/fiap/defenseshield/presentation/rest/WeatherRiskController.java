package br.com.fiap.defenseshield.presentation.rest;

import br.com.fiap.defenseshield.application.dto.WeatherRiskResponse;
import br.com.fiap.defenseshield.application.port.in.WeatherRiskUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@Tag(name = "Weather Risk", description = "Consulta climatica externa via Open-Meteo.")
public class WeatherRiskController {

    private final WeatherRiskUseCase weatherRiskUseCase;

    public WeatherRiskController(WeatherRiskUseCase weatherRiskUseCase) {
        this.weatherRiskUseCase = weatherRiskUseCase;
    }

    @GetMapping("/api/weather-risk")
    @Operation(
            summary = "Consultar risco climatico externo",
            description = "Consome a API REST Open-Meteo sem chave de API e retorna temperatura, chuva, vento e uma mensagem de risco."
    )
    public ResponseEntity<WeatherRiskResponse> getWeatherRisk(
            @RequestParam @NotNull @DecimalMin("-90.0") @DecimalMax("90.0") Double latitude,
            @RequestParam @NotNull @DecimalMin("-180.0") @DecimalMax("180.0") Double longitude
    ) {
        return ResponseEntity.ok(weatherRiskUseCase.getWeatherRisk(latitude, longitude));
    }
}
