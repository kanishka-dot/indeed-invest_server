package com.example.indeed.invest.model;

import jakarta.persistence.Embeddable;

import java.util.Date;

@Embeddable
public class KeyDayId {

    private String key;
    private Date date;

    public KeyDayId(String key, Date date) {
        this.key = key;
        this.date = date;
    }
}
