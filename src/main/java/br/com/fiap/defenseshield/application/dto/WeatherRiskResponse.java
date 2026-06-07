package br.com.fiap.defenseshield.application.dto;

public record WeatherRiskResponse(
        Double latitude,
        Double longitude,
        Double temperatureCelsius,
        Double rainMillimeters,
        Double windSpeedKmh,
        String message
) {
}
