package com.jump.assessment.controller;

import com.jump.assessment.entity.ConversionHistory;
import com.jump.assessment.service.CurrencyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/currency")
@RequiredArgsConstructor
public class CurrencyController {

    private final CurrencyService currencyService;

    @PostMapping("/convert")
    public ResponseEntity<ConversionHistory> convertCurrency(@RequestParam BigDecimal amount,
                                                            @RequestParam String targetCurrency) {
        ConversionHistory result = currencyService.convertCurrency(amount, targetCurrency);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/history")
    public ResponseEntity<List<ConversionHistory>> getConversionHistory() {
        List<ConversionHistory> history = currencyService.getConversionHistory();
        return ResponseEntity.ok(history);
    }
}
