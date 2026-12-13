package com.example.indeed.invest.dto;

import lombok.Builder;
import lombok.Data;

@Data
public class RegimeForecastModelDTO {

    private HMMProbabilty hmm_probs;
    private LSTMProbabilty lstm_regime_probs;
    private String predicted_regime;
    private String predicted_regime_class;
    private String date;

    public RegimeForecastModelDTO() {
    }
}
