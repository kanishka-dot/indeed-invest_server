package com.example.indeed.invest.service;

import com.example.indeed.invest.dto.PastDaysClosePriceDTO;
import com.example.indeed.invest.model.Transaction;
import com.example.indeed.invest.repository.TransactionRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {
    @Autowired
    private final TransactionRepo transactionRepo;

    public void saveTransaction(MultipartFile file) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("M/d/yyyy");

        try {

            BufferedReader reader =
                    new BufferedReader(new InputStreamReader(file.getInputStream()));

            List<Transaction> transactionList = new ArrayList<>();

            String line;

            // skip header
            reader.readLine();


            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");

                Transaction transaction = new Transaction();

                Date date = Date.from(LocalDate.parse(data[0], formatter).atStartOfDay(ZoneId.systemDefault()).toInstant());
                transaction.setDateTime(date);
                transaction.setSymbol(data[1].trim());
                transaction.setOpen(Double.parseDouble(data[2].trim()));
                transaction.setHigh(Double.parseDouble(data[3].trim()));
                transaction.setLow(Double.parseDouble(data[4].trim()));
                transaction.setClose(Double.parseDouble(data[5].trim()));
                transaction.setVolume(Double.parseDouble(data[6].trim()));

                transactionList.add(transaction);
            }


            transactionRepo.saveAll(transactionList);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }

    public PastDaysClosePriceDTO pastDaysClosePriceData(String symbol, int days) {
        List<Transaction> transactions = transactionRepo.selectPastDaysClosePriceData(symbol, days);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM dd");

        if (transactions == null || transactions.isEmpty()) {
            return PastDaysClosePriceDTO.builder()
                    .subtitle("Last " + days + " Trading Days")
                    .categories(new String[0])
                    .data(new float[0])
                    .highestValue(0)
                    .lowestValue(0)
                    .latestValue(0)
                    .build();
        }


            String[] categories = new String[transactions.size()];
            float[] data = new float[transactions.size()];
            float latestValue = 0;
            float highestValue = 0;
            float lowestValue = (float) transactions.get(0).getClose();

            for (int i = 0; i < transactions.size(); i++) {
                Transaction transaction = transactions.get(i);
                // Close price
                float closePrice = (float) transaction.getClose();

                data[i] = closePrice;

                // Date category
                LocalDate date = transaction.getDateTime()
                        .toInstant()
                        .atZone(ZoneId.systemDefault())
                        .toLocalDate();

                categories[i] = date.format(formatter);

                // Highest
                if (closePrice > highestValue) {
                    highestValue = closePrice;
                }

                // Lowest
                if (closePrice < lowestValue) {
                    lowestValue = closePrice;
                }

                latestValue = closePrice;
            }

        return PastDaysClosePriceDTO.builder()
                .subtitle("Last " + days + " Trading Days")
                .categories(categories)
                .data(data)
                .highestValue(highestValue)
                .lowestValue(lowestValue)
                .latestValue(latestValue)
                .build();
    }
}
