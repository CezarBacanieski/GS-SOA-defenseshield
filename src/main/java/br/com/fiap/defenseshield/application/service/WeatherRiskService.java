package br.com.fiap.defenseshield.application.service;

import br.com.fiap.defenseshield.application.dto.WeatherRiskResponse;
import br.com.fiap.defenseshield.application.port.in.WeatherRiskUseCase;
import br.com.fiap.defenseshield.application.port.out.WeatherProviderPort;
import org.springframework.stereotype.Service;

@Service
public class WeatherRiskService implements WeatherRiskUseCase {

    private final WeatherProviderPort weatherProviderPort;

    public WeatherRiskService(WeatherProviderPort weatherProviderPort) {
        this.weatherProviderPort = weatherProviderPort;
    }

    @Override
    public WeatherRiskResponse getWeatherRisk(Double latitude, Double longitude) {
        return weatherProviderPort.getWeatherRisk(latitude, longitude);
    }
}
