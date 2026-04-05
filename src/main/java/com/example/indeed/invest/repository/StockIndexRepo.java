package com.example.indeed.invest.repository;

import com.example.indeed.invest.model.StockIndex;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockIndexRepo extends JpaRepository<StockIndex, Long> {

    StockIndex findBySymbol(String symbol);
}
