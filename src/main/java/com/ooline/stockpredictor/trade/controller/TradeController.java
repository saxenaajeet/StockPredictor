package com.ooline.stockpredictor.trade.controller;

import com.ooline.stockpredictor.common.responses.ApiResponse;
import com.ooline.stockpredictor.trade.dto.TradeRequest;
import com.ooline.stockpredictor.trade.model.Trade;
import com.ooline.stockpredictor.trade.service.TradeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/trades")
public class TradeController {

    private final TradeService tradeService;

    public TradeController(TradeService tradeService) {
        this.tradeService = tradeService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Trade>> addTrade(@Valid @RequestBody TradeRequest request) {
        ApiResponse<Trade> response = tradeService.addTrade(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse<List<Trade>>> getTradesByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(tradeService.getTradesByUserId(userId));
    }

    @GetMapping("/user/{userId}/symbol/{symbol}")
    public ResponseEntity<ApiResponse<List<Trade>>> getTradesByUserIdAndSymbol(
            @PathVariable Long userId,
            @PathVariable String symbol) {

        return ResponseEntity.ok(tradeService.getTradesByUserIdAndSymbol(userId, symbol));
    }

    @DeleteMapping("/{tradeId}")
    public ResponseEntity<ApiResponse<Void>> deleteTrade(@PathVariable Long tradeId) {
        return ResponseEntity.ok(tradeService.deleteTrade(tradeId));
    }
}