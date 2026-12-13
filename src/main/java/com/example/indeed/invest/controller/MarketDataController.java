package com.example.indeed.invest.controller;

import com.example.indeed.invest.dto.CompanyProfileDTO;
import com.example.indeed.invest.dto.StockIndexDTO;
import com.example.indeed.invest.exception.StockNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.example.indeed.invest.service.MarketDataService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/market")
@RequiredArgsConstructor
public class MarketDataController {

    private final MarketDataService marketDataService;

    @GetMapping("/index/{symbol}")
    public StockIndexDTO getStockIndex(@PathVariable String symbol) throws StockNotFoundException {
        return marketDataService.getStockPrice(symbol);
    }

    @GetMapping("/companyProfile/{symbol}")
    public CompanyProfileDTO getCompanyProfile(@PathVariable String symbol) throws StockNotFoundException {
        return marketDataService.getCompanyProfile(symbol);
    }
}
