package com.jump.assessment.service;

import com.jump.assessment.entity.ConversionHistory;
import com.jump.assessment.repository.ConversionHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CurrencyService {

    private final ConversionHistoryRepository conversionHistoryRepository;
    private static final String API_URL = "https://open.er-api.com/v6/latest/USD";
    private final RestTemplate restTemplate;

    public ConversionHistory convertCurrency(BigDecimal usdAmount, String targetCurrency) {
        Map<String, Object> response = restTemplate.getForObject(API_URL, Map.class);
        Map<String, Object> rates = (Map<String, Object>) response.get("rates");

        Object rateObj = rates.get(targetCurrency);
        double rate = (rateObj instanceof Integer) ? ((Integer) rateObj).doubleValue() : (Double) rateObj;
        BigDecimal exchangeRate = BigDecimal.valueOf(rate);
        BigDecimal convertedAmount = usdAmount.multiply(exchangeRate).setScale(2, RoundingMode.HALF_UP);

        ConversionHistory conversionHistory = ConversionHistory.builder()
                .usdAmount(usdAmount)
                .targetCurrency(targetCurrency)
                .convertedAmount(convertedAmount)
                .exchangeRate(exchangeRate)
                .build();

        return conversionHistoryRepository.save(conversionHistory);
    }

    public List<ConversionHistory> getConversionHistory() {
        return conversionHistoryRepository.findAllByOrderByConversionDateDesc();
    }
}
