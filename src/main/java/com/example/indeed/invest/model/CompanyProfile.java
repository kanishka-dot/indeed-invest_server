package com.example.indeed.invest.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class CompanyProfile {


    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    @Column(name="ID")
    private long id;
    @Column(name="SYMBOL", nullable = false, unique = true)
    private String symbol;

    //    General Information
    @Column(name="profile", columnDefinition = "TEXT")
    private String companyProfile;
    @Column(name="sector")
    private String sector;
    @Column(name="industry")
    private String industry;
    @Column(name="listedyear")
    private int listedSince;
    @Column(name="location")
    private String location;
    @Column(name="website")
    private String website;

    // Business performance
    @Column(name="revgrowth")
    private float revGrowth;
    @Column(name="profitgrowth")
    private float profitGrowth;
    @Column(name="eps")
    private float eps;
    @Column(name="pe")
    private float pe;
    @Column(name="dividendyield")
    private float dividendYield;

    // Business segments
    @Column(name="segments")
    private String segments;


}
