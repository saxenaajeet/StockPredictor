package com.ooline.stockpredictor.stock.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class StockHistoryResponse {

    private String symbol;
    private List<Double> prices;
}