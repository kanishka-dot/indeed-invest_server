package com.example.indeed.invest.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Data
@Entity
public class Inflation {

    @Id
    private Date date;
    private double ccpi;
    private double ncpi;

}
