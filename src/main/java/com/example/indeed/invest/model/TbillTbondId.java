package com.example.indeed.invest.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.Date;

@Embeddable
public class TbillTbondId {

    private Date date;
    private String key;
    private int days;

    public TbillTbondId(Date date, String key, int days) {
        this.date = date;
        this.key = key;
        this.days = days;
    }
}
