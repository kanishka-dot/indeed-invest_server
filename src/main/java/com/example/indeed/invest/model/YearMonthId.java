package com.example.indeed.invest.model;

import jakarta.persistence.Embeddable;

import java.io.Serializable;

@Embeddable
public class YearMonthId implements Serializable {

    private int year;

    private int month;

    public YearMonthId() {
    }

    public YearMonthId(int year, int month) {
        this.year = year;
        this.month = month;
    }

}
