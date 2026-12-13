package com.example.indeed.invest.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class LSTMProbabilty {
    private float Bear;
    private float Neutral;
    private float Bull;
}
