package com.example.indeed.invest.model;

import jakarta.persistence.Embeddable;

@Embeddable
public class KeyYearId {
    private String key;
    private int year;

    public KeyYearId(String key, int year) {
        this.key = key;
        this.year = year;
    }
}
