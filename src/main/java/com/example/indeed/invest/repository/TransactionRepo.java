package com.example.indeed.invest.repository;

import com.example.indeed.invest.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TransactionRepo extends JpaRepository<Transaction, Long> {

    @Query(value="SELECT *\n" +
            "FROM public.transaction\n" +
            "WHERE symbol = :symbol\n" +
            "  AND datetime >= (\n" +
            "      SELECT MAX(datetime) - (:days * INTERVAL '1 day')\n" +
            "      FROM public.transaction\n" +
            "      WHERE symbol = :symbol\n" +
            "  )\n" +
            "ORDER BY datetime;", nativeQuery = true)
    List<Transaction> selectPastDaysClosePriceData(String symbol, int days);

}
