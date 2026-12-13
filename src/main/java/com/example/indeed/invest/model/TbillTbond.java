package com.example.indeed.invest.model;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import lombok.Data;

@Data
@Entity
public class TbillTbond {

    @EmbeddedId
    private TbillTbondId id;
    @Column(name = "rate")
    private int rate;
}
