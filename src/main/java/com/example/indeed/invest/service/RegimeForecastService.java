package com.example.indeed.invest.service;

import com.example.indeed.invest.client.RegimeForecastClient;
import com.example.indeed.invest.dto.RegimeForecastDTO;
import com.example.indeed.invest.dto.RegimeForecastModelDTO;
import com.example.indeed.invest.projection.RegimeForecastProjection;
import com.example.indeed.invest.repository.RegimeForecastRepo;
import com.example.indeed.invest.utility.DateTimeFormat;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class RegimeForecastService {
    private RegimeForecastRepo regimeForecastRepo;
    private RegimeForecastClient regimeForecastClient;

    public RegimeForecastService(RegimeForecastClient regimeForecastClient, RegimeForecastRepo regimeForecastRepo) {
        this.regimeForecastClient = regimeForecastClient;
        this.regimeForecastRepo = regimeForecastRepo;
    }

    public List<RegimeForecastProjection> getRegimeForecastDate(String symbol, Date frmDate, Date toDate){
         return regimeForecastRepo.selectRegimeForecastData(symbol, frmDate);
     }

    public RegimeForecastDTO getRegimeForecast(String symbol) {
        String lastForecastDate = "2025-03-28";

        RegimeForecastDTO regimeForecastDTOClient= null;
        List<RegimeForecastProjection> regimeForecastProjections = regimeForecastRepo.selectRegimeForecastData(symbol, DateTimeFormat.getDateFromString(lastForecastDate, "yyyy-MM-dd"));

        if (!regimeForecastProjections.isEmpty()) {
            RegimeForecastModelDTO regimeForecastModelDTO  = regimeForecastClient.getRegimeForecastedData(symbol, regimeForecastProjections);

            if(regimeForecastModelDTO != null) {
                float bear = regimeForecastModelDTO.getLstm_regime_probs().getBear() * 100;
                float neutral = regimeForecastModelDTO.getLstm_regime_probs().getNeutral() * 100;
                float bull = regimeForecastModelDTO.getLstm_regime_probs().getBull() * 100;
                regimeForecastDTOClient = RegimeForecastDTO.builder()
                        .predictedRegime(regimeForecastModelDTO.getPredicted_regime())
                        .bearProbability(bear)
                        .neutralProbability(neutral)
                        .bullProbability(bull)
                        .predictionDate(regimeForecastModelDTO.getDate())
                        .confidence(getMax(bear, neutral, bull)).build();
            }
        }
        return regimeForecastDTOClient;
    }


    public static float getMax(float a, float b, float c) {
        float max = a;

        if (b > max) {
            max = b;
        }

        if (c > max) {
            max = c;
        }
        return max;
    }
}
