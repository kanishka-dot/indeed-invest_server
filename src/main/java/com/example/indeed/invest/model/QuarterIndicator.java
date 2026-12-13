package com.example.indeed.invest.model;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import lombok.Data;

@Data
@Entity
public class QuarterIndicator {

    @EmbeddedId
    private KeyYearId id;
    private double q1;
    private double q2;
    private double q3;
    private double q4;
}
