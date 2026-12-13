package com.example.indeed.invest.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CompanyProfileDTO {

    private String symbol;
    private String companyName;
    private String description;

    private String sector;
    private String industry;
    private String listedSince;
    private String headquarters;
    private String website;

    private String marketCap;
    private float revenueGrowth;
    private float profitGrowth;
    private float eps;
    private float peRatio;
    private float dividendYield;

    private String [] businessSegments;
}
