package br.com.fiap.defenseshield.application.dto;

import br.com.fiap.defenseshield.domain.enums.RiskType;
import br.com.fiap.defenseshield.domain.enums.Severity;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record RiskAlertRequest(
        @NotBlank(message = "title is required")
        @Size(min = 3, message = "title must have at least 3 characters")
        String title,

        @NotBlank(message = "description is required")
        String description,

        @NotNull(message = "riskType is required")
        RiskType riskType,

        @NotNull(message = "severity is required")
        Severity severity,

        @NotNull(message = "latitude is required")
        @DecimalMin(value = "-90.0", message = "latitude must be greater than or equal to -90")
        @DecimalMax(value = "90.0", message = "latitude must be less than or equal to 90")
        Double latitude,

        @NotNull(message = "longitude is required")
        @DecimalMin(value = "-180.0", message = "longitude must be greater than or equal to -180")
        @DecimalMax(value = "180.0", message = "longitude must be less than or equal to 180")
        Double longitude,

        @NotBlank(message = "source is required")
        String source,

        @NotNull(message = "detectedAt is required")
        LocalDateTime detectedAt
) {
}
