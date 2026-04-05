package com.example.indeed.invest.client;

import com.example.indeed.invest.model.ExternalStockResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
@RequiredArgsConstructor
public class MarketDataClient {

    private final WebClient webClient;

    public ExternalStockResponse getStockPrice(String symbol) {
        return webClient.post()
                .uri("https://www.cse.lk/api/companyInfoSummery?symbol={symbol}", symbol)
                .retrieve()
                .bodyToMono(ExternalStockResponse.class)
                .block(); // blocking for simplicity
    }
}
