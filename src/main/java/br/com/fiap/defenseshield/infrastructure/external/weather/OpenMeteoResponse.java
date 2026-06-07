package br.com.fiap.defenseshield.infrastructure.external.weather;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record OpenMeteoResponse(
        CurrentWeather current
) {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record CurrentWeather(
            @JsonProperty("temperature_2m") Double temperatureCelsius,
            Double rain,
            @JsonProperty("wind_speed_10m") Double windSpeedKmh
    ) {
    }
}
