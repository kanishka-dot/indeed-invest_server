package com.example.indeed.invest.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Data
@Entity
public class Transaction {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    @Column(name="ID")
    private long id;
    @Column(name="SYMBOL", nullable = false)
    private String symbol;
    @Column(name="DATETIME")
    private Date dateTime;
    @Column(name="OPEN")
    private double open;
    @Column(name="HIGH")
    private double high;
    @Column(name="LOW")
    private double low;
    @Column(name="CLOSE")
    private double close;
    @Column(name="VOLUME")
    private double volume;

}
