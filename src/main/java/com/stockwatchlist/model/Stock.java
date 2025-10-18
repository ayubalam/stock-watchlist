package com.stockwatchlist.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "stocks")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Stock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long stockId; // stock_id

    @Column(length = 10, nullable = false)
    private String symbol; // stock ticker symbol (e.g., AAPL)

    @Column(length = 100, nullable = false)
    private String name; // full stock name

    @Column(precision = 10, scale = 2)
    private BigDecimal currentPrice; // current price

    @Column(length = 50)
    private String market; // market or exchange (e.g., NASDAQ)

    @OneToMany(mappedBy = "stock", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Watchlist> watchlistItems; // One-to-Many relationship with Watchlist
}