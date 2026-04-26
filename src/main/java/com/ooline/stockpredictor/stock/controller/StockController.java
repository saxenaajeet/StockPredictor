package com.ooline.stockpredictor.stock.controller;

import org.springframework.http.ResponseEntity;

import com.ooline.stockpredictor.stock.model.Stock;
import com.ooline.stockpredictor.common.responses.ApiResponse;
import com.ooline.stockpredictor.stock.services.StockService;
import com.ooline.stockpredictor.stock.dto.StockHistoryResponse;
import com.ooline.stockpredictor.stock.dto.StockIndicatorResponse;
import com.ooline.stockpredictor.stock.dto.StockSearchResponse;


import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stocks")
public class StockController {

    private final StockService stockService;

    public StockController(StockService stockService) {
        this.stockService = stockService;
    }

    @GetMapping("/{symbol}")
    public ResponseEntity<ApiResponse<Stock>> getStock(@PathVariable String symbol) {
        return ResponseEntity.ok(stockService.getStock(symbol));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<StockSearchResponse>>> searchStocks(
            @RequestParam String keyword) {
        return ResponseEntity.ok(stockService.searchStocks(keyword));
    }

    @GetMapping("/{symbol}/history")
    public ResponseEntity<ApiResponse<StockHistoryResponse>> getStockHistory(
            @PathVariable String symbol) {
        return ResponseEntity.ok(stockService.getStockHistory(symbol));
    }

    @GetMapping("/{symbol}/indicators")
    public ResponseEntity<ApiResponse<StockIndicatorResponse>> getStockIndicators(
            @PathVariable String symbol) {
        return ResponseEntity.ok(stockService.getStockIndicators(symbol));
    }
}

