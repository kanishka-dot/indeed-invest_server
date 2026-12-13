package com.example.indeed.invest.repository;

import com.example.indeed.invest.model.CompanyProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyProfileRepo extends JpaRepository<CompanyProfile, Long> {
    CompanyProfile findBySymbol(String symbol);
}
