package com.ooline.stockpredictor.stock.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class StockSearchResponse {

    private String symbol;
    private String name;
}