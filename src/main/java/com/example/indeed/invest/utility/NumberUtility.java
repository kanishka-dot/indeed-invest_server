package com.example.indeed.invest.utility;

public class NumberUtility {

    public static String financialNumberCompact(float value) {

        if (value >= 1_000_000_000_000f) { //Trillion
            return String.format("%.1fTn", value / 1_000_000_000_000f);
        }

        if (value >= 1_000_000_000) { //Billion
            return String.format("%.1fBn", value / 1_000_000_000);
        }

        if (value >= 1_000_000) { //Million
            return String.format("%.1fMn", value / 1_000_000);
        }

        if (value >= 1_000) { //Thousand
            return String.format("%.1fK", value / 1_000);
        }

        return String.format("%.0f", value);
    }
}
