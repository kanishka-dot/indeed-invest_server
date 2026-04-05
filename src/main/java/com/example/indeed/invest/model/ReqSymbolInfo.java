package com.example.indeed.invest.model;

import lombok.Data;

import java.util.Objects;

@Data
public class ReqSymbolInfo {
    private long id;
    private String symbol;
    private String name;
    private String isin;
    private String issueDate;
    private long quantityIssued;
    private Float parValue;
    private Float issuedPrice;
    private Float lastTradedPrice;
    private Float hiTrade;
    private Float lowTrade;
    private Float closingPrice;
    private Float marketCap;
    private Float marketCapPercentage;
    private Float symbolIndexShareVolume;
    private Float change;
    private Float changePercentage;

    public float getIssuedPrice(){
        if(issuedPrice == null){
            return 0.0F;
        }
        return issuedPrice;
    }


    public float getParValue() {
        if(parValue == null){
            return 0.0F;
        }
        return parValue;
    }

    public float getLastTradedPrice() {
        if(lastTradedPrice == null){
            return 0.0F;
        }
        return lastTradedPrice;
    }

    public float getHiTrade() {
        if(hiTrade == null){
            return 0.0F;
        }
        return hiTrade;
    }

    public float getLowTrade() {
        if(lowTrade == null){
            return 0.0F;
        }
        return lowTrade;
    }

    public float getClosingPrice() {
        if(closingPrice == null){
            return 0.0F;
        }
        return closingPrice;
    }

    public float getMarketCap() {
        if(marketCap == null){
            return 0.0F;
        }
        return marketCap;
    }

    public float getMarketCapPercentage() {
        return Objects.requireNonNullElse(marketCapPercentage, 0.0F);
    }

    public float getSymbolIndexShareVolume() {
        return Objects.requireNonNullElse(symbolIndexShareVolume, 0.0F);
    }

    public float getChange() {
        if(change == null){
            return 0.0F;
        }
        return change;
    }

    public float getChangePercentage() {
        if(changePercentage == null){
            return 0.0F;
        }
        return changePercentage;
    }
}
