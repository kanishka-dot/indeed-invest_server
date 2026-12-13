package com.example.indeed.invest.repository;

import com.example.indeed.invest.model.Transaction;
import com.example.indeed.invest.projection.RegimeForecastProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Date;
import java.util.List;

public interface RegimeForecastRepo extends JpaRepository<Transaction, Long> {


    @Query(value="WITH gdp_quarterly AS (\n" +
            "    SELECT\n" +
            "        year,\n" +
            "        1 AS quarter,\n" +
            "        q1 AS gdp\n" +
            "    FROM public.quarter_indicator\n" +
            "    UNION ALL\n" +
            "    SELECT\n" +
            "        year,\n" +
            "        2 AS quarter,\n" +
            "        q2 AS gdp\n" +
            "    FROM public.quarter_indicator\n" +
            "    UNION ALL\n" +
            "    SELECT\n" +
            "        year,\n" +
            "        3 AS quarter,\n" +
            "        q3 AS gdp\n" +
            "    FROM public.quarter_indicator\n" +
            "    UNION ALL\n" +
            "    SELECT\n" +
            "        year,\n" +
            "        4 AS quarter,\n" +
            "        q4 AS gdp\n" +
            "    FROM public.quarter_indicator\n" +
            "),\n" +
            "gdp_dates AS (\n" +
            "    SELECT\n" +
            "        year,\n" +
            "        quarter,\n" +
            "        gdp,\n" +
            "        make_date(\n" +
            "            year,\n" +
            "            ((quarter - 1) * 3) + 1,\n" +
            "            1\n" +
            "        ) AS quarter_date\n" +
            "    FROM gdp_quarterly\n" +
            "),\n" +
            "-- ==========================================\n" +
            "-- USD quarterly average (([\"year\",\"quarter\"]).mean())\n" +
            "-- ==========================================\n" +
            "usd_quarterly AS (\n" +
            "    SELECT\n" +
            "        EXTRACT(YEAR FROM d.date)::int AS year,\n" +
            "        EXTRACT(QUARTER FROM d.date)::int AS quarter,\n" +
            "        AVG(d.rate) AS avgusd\n" +
            "    FROM public.day_indicator d\n" +
            "    WHERE d.key = 'USD'\n" +
            "      AND d.rate IS NOT NULL\n" +
            "    GROUP BY 1, 2\n" +
            "),\n" +
            "usd_dates AS (\n" +
            "    SELECT\n" +
            "        year,\n" +
            "        quarter,\n" +
            "        avgusd,\n" +
            "        make_date(\n" +
            "            year,\n" +
            "            ((quarter - 1) * 3) + 1,\n" +
            "            1\n" +
            "        ) AS quarter_date\n" +
            "    FROM usd_quarterly\n" +
            ")\n" +
            "SELECT\n" +
            "    -- Transaction data\n" +
            "    t.datetime AS \"date\",\n" +
            "    t.open,\n" +
            "    t.high,\n" +
            "    t.low,\n" +
            "    t.close,\n" +
            "    t.volume,\n" +
            "    -- Inflation\n" +
            "    COALESCE(ccpi_data.ccpi, 0) AS \"Inflation\",\n" +
            "    -- OPR\n" +
            "    COALESCE(opr_data.opr, 0) AS opr,\n" +
            "    -- USD/LKR (quarterly average)\n" +
            "    COALESCE(usd_data.avgusd, 0) AS avgusd,\n" +
            "    -- GDP\n" +
            "    COALESCE(gdp_data.gdp, 0) AS gdp\n" +
            "FROM public.transaction t\n" +
            "-- ==========================================\n" +
            "-- CCPI\n" +
            "-- ==========================================\n" +
            "LEFT JOIN LATERAL (\n" +
            "    SELECT\n" +
            "        i.ccpi\n" +
            "    FROM public.inflation i\n" +
            "    WHERE i.date <= t.datetime::date\n" +
            "      AND i.ccpi IS NOT NULL\n" +
            "    ORDER BY i.date DESC\n" +
            "    LIMIT 1\n" +
            ") ccpi_data ON TRUE\n" +
            "-- ==========================================\n" +
            "-- OPR\n" +
            "-- ==========================================\n" +
            "LEFT JOIN LATERAL (\n" +
            "    SELECT\n" +
            "        d.rate AS opr\n" +
            "    FROM public.day_indicator d\n" +
            "    WHERE d.date <= t.datetime::date\n" +
            "      AND d.key = 'OPR'\n" +
            "      AND d.rate IS NOT NULL\n" +
            "    ORDER BY d.date DESC\n" +
            "    LIMIT 1\n" +
            ") opr_data ON TRUE\n" +
            "-- ==========================================\n" +
            "-- USD (quarterly average, as-of join on quarter start)\n" +
            "-- ==========================================\n" +
            "LEFT JOIN LATERAL (\n" +
            "    SELECT\n" +
            "        ud.avgusd\n" +
            "    FROM usd_dates ud\n" +
            "    WHERE ud.quarter_date <= t.datetime::date\n" +
            "      AND ud.avgusd IS NOT NULL\n" +
            "    ORDER BY ud.quarter_date DESC\n" +
            "    LIMIT 1\n" +
            ") usd_data ON TRUE\n" +
            "-- ==========================================\n" +
            "-- GDP\n" +
            "-- ==========================================\n" +
            "LEFT JOIN LATERAL (\n" +
            "    SELECT\n" +
            "        gd.gdp\n" +
            "    FROM gdp_dates gd\n" +
            "    WHERE gd.quarter_date <= t.datetime::date\n" +
            "      AND gd.gdp IS NOT NULL\n" +
            "    ORDER BY gd.quarter_date DESC\n" +
            "    LIMIT 1\n" +
            ") gdp_data ON TRUE\n" +
            "-- ==========================================\n" +
            "-- Transaction filtering\n" +
            "-- ==========================================\n" +
            "WHERE t.symbol = :symbol\n" +
            "  AND t.datetime > :fromDate \n" +
            "ORDER BY t.datetime;", nativeQuery = true)
    List<RegimeForecastProjection> selectRegimeForecastData(
            @Param("symbol") String symbol,
            @Param("fromDate") Date fromDate
    );
}
