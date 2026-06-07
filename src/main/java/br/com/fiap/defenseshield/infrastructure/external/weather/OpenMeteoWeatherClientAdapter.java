package br.com.fiap.defenseshield.infrastructure.external.weather;

import br.com.fiap.defenseshield.application.dto.WeatherRiskResponse;
import br.com.fiap.defenseshield.application.port.out.WeatherProviderPort;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.time.Duration;

@Component
public class OpenMeteoWeatherClientAdapter implements WeatherProviderPort {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public OpenMeteoWeatherClientAdapter(
            RestTemplateBuilder restTemplateBuilder,
            @Value("${defenseshield.weather.open-meteo-base-url}") String baseUrl
    ) {
        this.restTemplate = restTemplateBuilder
                .setConnectTimeout(Duration.ofSeconds(3))
                .setReadTimeout(Duration.ofSeconds(5))
                .build();
        this.baseUrl = baseUrl;
    }

    @Override
    public WeatherRiskResponse getWeatherRisk(Double latitude, Double longitude) {
        String url = UriComponentsBuilder.fromHttpUrl(baseUrl)
                .queryParam("latitude", latitude)
                .queryParam("longitude", longitude)
                .queryParam("current", "temperature_2m,rain,wind_speed_10m")
                .queryParam("timezone", "auto")
                .toUriString();

        try {
            OpenMeteoResponse response = restTemplate.getForObject(url, OpenMeteoResponse.class);
            if (response == null || response.current() == null) {
                return unavailable(latitude, longitude, "Weather data was not returned by Open-Meteo.");
            }

            OpenMeteoResponse.CurrentWeather current = response.current();
            return new WeatherRiskResponse(
                    latitude,
                    longitude,
                    current.temperatureCelsius(),
                    current.rain(),
                    current.windSpeedKmh(),
                    buildMessage(current)
            );
        } catch (RestClientException exception) {
            return unavailable(latitude, longitude, "Weather service is unavailable. Main risk-alert flow can continue without weather data.");
        }
    }

    private String buildMessage(OpenMeteoResponse.CurrentWeather current) {
        double rain = current.rain() == null ? 0.0 : current.rain();
        double wind = current.windSpeedKmh() == null ? 0.0 : current.windSpeedKmh();

        if (rain >= 20.0 || wind >= 60.0) {
            return "Weather conditions indicate elevated operational risk.";
        }
        if (rain >= 5.0 || wind >= 35.0) {
            return "Weather conditions require monitoring.";
        }
        return "Weather conditions do not indicate immediate risk.";
    }

    private WeatherRiskResponse unavailable(Double latitude, Double longitude, String message) {
        return new WeatherRiskResponse(latitude, longitude, null, null, null, message);
    }
}
