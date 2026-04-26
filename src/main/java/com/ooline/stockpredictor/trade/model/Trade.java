package com.ooline.stockpredictor.trade.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "trades")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Trade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long tradeId;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private String symbol;

    @Column(nullable = false)
    private String tradeType; // BUY / SELL

    @Column(nullable = false)
    private Integer quantity;

    @Column(nullable = false)
    private Double price;

    private LocalDateTime tradeDateTime;

    @PrePersist
    public void prePersist() {
        this.tradeDateTime = LocalDateTime.now();
        this.symbol = this.symbol.toUpperCase();
        this.tradeType = this.tradeType.toUpperCase();
    }
}