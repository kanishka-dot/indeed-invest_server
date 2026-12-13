package com.example.indeed.invest.dto;

import lombok.Builder;
import lombok.Data;

import java.util.Date;

@Data
@Builder
public class RegimeForecastDTO {
    private String predictionDate;
    private String predictedRegime;
    private float confidence;
    private float bearProbability;
    private float neutralProbability;
    private float bullProbability;
}
