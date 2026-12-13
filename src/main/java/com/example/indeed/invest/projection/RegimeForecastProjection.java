package com.example.indeed.invest.projection;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Date;

public interface RegimeForecastProjection {


    @JsonProperty("date")
    Date getDate();

    @JsonProperty("high")
    Double getHigh();

    @JsonProperty("low")
    Double getLow();

    @JsonProperty("open")
    Double getOpen();

    @JsonProperty("close")
    Double getClose();

    @JsonProperty("volume")
    Double getVolume();

    @JsonProperty("Inflation")
    Double getInflation();

    @JsonProperty("opr")
    Double getOpr();

    @JsonProperty("avgusd")
    Double getAvgusd();

    @JsonProperty("gdp")
    Double getGdp();
}
