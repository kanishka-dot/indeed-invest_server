package com.example.indeed.invest.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PastDaysClosePriceDTO {
    static final String title = "Closing Price";
    String subtitle;
    static final String seriesName = "Closing Price";
    String[] categories;
    float[] data;
    float latestValue;
    float highestValue;
    float lowestValue;
}
