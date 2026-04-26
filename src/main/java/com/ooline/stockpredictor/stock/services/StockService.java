package com.ooline.stockpredictor.stock.services;

import com.ooline.stockpredictor.common.responses.ApiResponse;
import com.ooline.stockpredictor.stock.dto.StockHistoryResponse;
import com.ooline.stockpredictor.stock.dto.StockIndicatorResponse;
import com.ooline.stockpredictor.stock.dto.StockSearchResponse;
import com.ooline.stockpredictor.stock.model.Stock;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class StockService {

    public ApiResponse<Stock> getStock(String symbol) {
        Stock stock = Stock.builder()
                .symbol(symbol.toUpperCase())
                .name("Mock Company")
                .price(100.0)
                .build();

        return new ApiResponse<>("Stock fetched successfully", true, stock);
    }

    public ApiResponse<List<StockSearchResponse>> searchStocks(String keyword) {
        List<StockSearchResponse> results = List.of(
                new StockSearchResponse("AAPL", "Apple Inc."),
                new StockSearchResponse("TSLA", "Tesla Inc.")
        );

        return new ApiResponse<>("Stocks searched successfully", true, results);
    }

    public ApiResponse<StockHistoryResponse> getStockHistory(String symbol) {
        StockHistoryResponse history = new StockHistoryResponse(
                symbol.toUpperCase(),
                List.of(100.0, 102.5, 101.0, 105.0)
        );

        return new ApiResponse<>("Stock history fetched successfully", true, history);
    }

    public ApiResponse<StockIndicatorResponse> getStockIndicators(String symbol) {
        StockIndicatorResponse indicators = new StockIndicatorResponse(
                symbol.toUpperCase(),
                65.5,
                101.2,
                98.7
        );

        return new ApiResponse<>("Stock indicators fetched successfully", true, indicators);
    }
}