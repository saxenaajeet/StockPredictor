package com.ooline.stockpredictor.trade.service;

import com.ooline.stockpredictor.common.responses.ApiResponse;
import com.ooline.stockpredictor.common.exception.ResourceNotFoundException;
import com.ooline.stockpredictor.trade.dto.TradeRequest;
import com.ooline.stockpredictor.trade.model.Trade;
import com.ooline.stockpredictor.trade.repository.TradeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TradeService {

    private final TradeRepository tradeRepository;

    public TradeService(TradeRepository tradeRepository) {
        this.tradeRepository = tradeRepository;
    }

    public ApiResponse<Trade> addTrade(TradeRequest request) {

        String tradeType = request.getTradeType().toUpperCase();

        if (!tradeType.equals("BUY") && !tradeType.equals("SELL")) {
            throw new RuntimeException("Trade type must be BUY or SELL");
        }

        Trade trade = Trade.builder()
                .userId(request.getUserId())
                .symbol(request.getSymbol().toUpperCase())
                .tradeType(tradeType)
                .quantity(request.getQuantity())
                .price(request.getPrice())
                .build();

        Trade savedTrade = tradeRepository.save(trade);

        return new ApiResponse<>("Trade added successfully", true, savedTrade);
    }

    public ApiResponse<List<Trade>> getTradesByUserId(Long userId) {
        List<Trade> trades = tradeRepository.findByUserId(userId);

        return new ApiResponse<>("Trades fetched successfully", true, trades);
    }

    public ApiResponse<List<Trade>> getTradesByUserIdAndSymbol(Long userId, String symbol) {
        List<Trade> trades = tradeRepository.findByUserIdAndSymbol(userId, symbol.toUpperCase());

        return new ApiResponse<>("Trades fetched successfully", true, trades);
    }

    public ApiResponse<Void> deleteTrade(Long tradeId) {
        Trade trade = tradeRepository.findById(tradeId)
                .orElseThrow(() -> new ResourceNotFoundException("Trade not found"));

        tradeRepository.delete(trade);

        return new ApiResponse<>("Trade deleted successfully", true);
    }
}