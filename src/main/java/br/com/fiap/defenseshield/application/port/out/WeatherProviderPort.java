package br.com.fiap.defenseshield.application.port.out;

import br.com.fiap.defenseshield.application.dto.WeatherRiskResponse;

public interface WeatherProviderPort {

    WeatherRiskResponse getWeatherRisk(Double latitude, Double longitude);
}
