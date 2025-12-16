package com.jump.assessment.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "conversion_history")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConversionHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "usd_amount")
    private BigDecimal usdAmount;

    @Column(name = "target_currency")
    private String targetCurrency;


    @Column(name = "converted_amount")
    private BigDecimal convertedAmount;


    @Column(name = "exchange_rate")
    private BigDecimal exchangeRate;

    @Column(name = "conversion_date")
    private LocalDateTime conversionDate;

    @PrePersist
    protected  void onPrePersist() {
        this.conversionDate = LocalDateTime.now();
    }


}
