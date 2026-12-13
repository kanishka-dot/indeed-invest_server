package com.example.indeed.invest.utility;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;

public class DateTimeFormat {

    public static String dd_MMM_yyyy = "dd/MMM/yyyy";

    public static Date getDateFromString(String date, String pattern){
        SimpleDateFormat sdf = new SimpleDateFormat(pattern);
        // Parse the string into a LocalDate object
        try {
            return sdf.parse(date);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    public static Date getCurrentDate() {
        LocalDate localDate = LocalDate.now();

        // Direct conversion via java.sql.Date
        return java.sql.Date.valueOf(localDate);
    }
}
