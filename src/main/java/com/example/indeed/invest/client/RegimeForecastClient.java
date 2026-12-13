package com.example.indeed.invest.client;

import com.example.indeed.invest.dto.RegimeForecastModelDTO;
import com.example.indeed.invest.projection.RegimeForecastProjection;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Component
@RequiredArgsConstructor
public class RegimeForecastClient {
    private final WebClient webClient;

    public RegimeForecastModelDTO getRegimeForecastedData(String symbol, List<RegimeForecastProjection> dataset) {
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("history", dataset);
        return webClient.post()
                .uri(Objects.equals(symbol, "JKH.N0000") ? "http://127.0.0.1:8000/predict/jkh" : "http://127.0.0.1:8000/predict")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(requestBody)
                .retrieve()
                .onStatus(
                        status -> status.isError(),
                        response -> response.bodyToMono(String.class)
                                .map(body -> new RuntimeException(
                                        "Python API error: " + body
                                ))
                )
                .bodyToMono(RegimeForecastModelDTO.class)
                .block(); // blocking for simplicity
    }

}
