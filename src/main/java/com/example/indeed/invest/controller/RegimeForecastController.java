package com.example.indeed.invest.controller;

import com.example.indeed.invest.dto.RegimeForecastDTO;
import com.example.indeed.invest.projection.RegimeForecastProjection;
import com.example.indeed.invest.service.RegimeForecastService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.util.Date;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v.1/regimeforecast")
public class RegimeForecastController {

    private RegimeForecastService regimeForecastService;

    public RegimeForecastController(RegimeForecastService regimeForecastService) {
        this.regimeForecastService = regimeForecastService;
    }

    @GetMapping
    public ResponseEntity<List<RegimeForecastProjection>> getMarketData(
            @RequestParam String symbol,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            Date from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            Date to) {
        return ResponseEntity.ok(regimeForecastService.getRegimeForecastDate(symbol, from, to));
    }


    @GetMapping("/spsl20")
    public ResponseEntity<RegimeForecastDTO> getRegimeForecastDataSPSL() {
        return ResponseEntity.ok(regimeForecastService.getRegimeForecast("S&PSL20"));
    }

    @GetMapping("/{symbol}")
    public ResponseEntity<RegimeForecastDTO> getRegimeForecastData(@PathVariable String symbol) {
        return ResponseEntity.ok(regimeForecastService.getRegimeForecast(symbol));
    }

}
