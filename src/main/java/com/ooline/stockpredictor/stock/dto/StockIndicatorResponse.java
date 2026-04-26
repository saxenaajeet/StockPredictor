package com.ooline.stockpredictor.stock.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class StockIndicatorResponse {

    private String symbol;
    private Double rsi;
    private Double movingAverage;
    private Double ema;
}