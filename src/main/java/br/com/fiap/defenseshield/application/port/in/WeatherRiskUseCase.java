package br.com.fiap.defenseshield.application.port.in;

import br.com.fiap.defenseshield.application.dto.WeatherRiskResponse;

public interface WeatherRiskUseCase {

    WeatherRiskResponse getWeatherRisk(Double latitude, Double longitude);
}
