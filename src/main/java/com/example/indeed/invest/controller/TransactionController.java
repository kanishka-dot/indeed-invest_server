package com.example.indeed.invest.controller;

import com.example.indeed.invest.dto.PastDaysClosePriceDTO;
import com.example.indeed.invest.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@CrossOrigin(origins = "*")
@Controller
@RequestMapping("api/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;


    @PostMapping("/upload")
    public ResponseEntity<String> uploadExcelFile(@RequestParam("file") MultipartFile file) {

        if (file.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("Please upload an Excel file");
        }

        transactionService.saveTransaction(file);

        return ResponseEntity.ok("Excel data saved successfully");
    }

    @GetMapping("/past_transactions")
    public ResponseEntity<PastDaysClosePriceDTO> getPastClosePriceData(@RequestParam("symbol") String symbol, @RequestParam("days") int days) {
        return ResponseEntity.ok(transactionService.pastDaysClosePriceData(symbol, days));
    }


}
