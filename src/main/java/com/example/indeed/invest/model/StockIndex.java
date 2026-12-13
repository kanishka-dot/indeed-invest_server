package com.example.indeed.invest.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Data
@Entity
public class StockIndex {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    @Column(name="ID")
    private long id;
    @Column(name="SYMBOL", nullable = false, unique = true)
    private String symbol;
    @Column(name="NAME", nullable = false, unique = true)
    private String name;
    @Column(name="ISIN", nullable = false, unique = true)
    private String isin;
    @Column(name="ISSUEDATE")
    private Date issueDate;
    @Column(name="QUANTITYISSUED")
    private long quantityIssued;
    @Column(name="PARVALUE")
    private float parValue;
    @Column(name="ISSUEDPRICE")
    private float issuedPrice;
    @Column(name="LASTTRADEDPRICE")
    private float lastTradedPrice;
    @Column(name="HITRADE")
    private float hiTrade;
    @Column(name="LOWTRADE")
    private float lowTrade;
    @Column(name="CLOSINGPRICE")
    private float closingPrice;
    @Column(name="MARKETCAP")
    private float marketCap;
    @Column(name="MARKETCAPPERCENTAGE")
    private float marketCapPercentage;
    @Column(name="SYMBOLINDEXSHAREVOLUME")
    private float symbolIndexShareVolume;
    @Column(name="CHANGE")
    private float change;
    @Column(name="CHANGEPERCENTAGE")
    private float changePercentage;

    // JOIN USING SYMBOL
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "SYMBOL",
            referencedColumnName = "SYMBOL",
            insertable = false,
            updatable = false
    )
    private CompanyProfile companyProfile;

}
