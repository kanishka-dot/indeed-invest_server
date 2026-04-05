package com.example.indeed.invest.dto;

import jakarta.persistence.Column;
import lombok.Builder;
import lombok.Data;

import java.util.Date;

@Data
@Builder
public class StockIndexDTO {
    private long id;
    private String symbol;
    private String name;
    private String isin;
    private Date issueDate;
    private long quantityIssued;
    private float parValue;
    private float issuedPrice;
    private float lastTradedPrice;
    private float hiTrade;
    private float lowTrade;
    private float closingPrice;
    private float marketCap;
    private float marketCapPercentage;
    private float symbolIndexShareVolume;
    private float change;
    private float changePercentage;
}