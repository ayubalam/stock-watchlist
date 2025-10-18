package com.stockwatchlist.service;

import com.stockwatchlist.model.Stock;
import com.stockwatchlist.repository.StockRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
public class Stockservice {

    @Autowired
    private StockRepository stockRepository;

    public List<Stock> findAllStocks() {
        return stockRepository.findAll();
    }

    public Stock findStockById(Long stockId) {
        return stockRepository.findById(stockId)
                .orElseThrow(() -> new IllegalArgumentException("Stock not found with ID: " + stockId));
    }

    // This runs on application start to ensure stocks are available
    public void initializeMockStocks() {
        if (stockRepository.count() == 0) {
            stockRepository.save(new Stock(null, "AAPL", "Apple Inc.", new BigDecimal("170.50"), "NASDAQ", null));
            stockRepository.save(new Stock(null, "MSFT", "Microsoft Corp.", new BigDecimal("415.25"), "NASDAQ", null));
            stockRepository.save(new Stock(null, "GOOGL", "Alphabet Inc.", new BigDecimal("145.88"), "NASDAQ", null));
            stockRepository.save(new Stock(null, "TSLA", "Tesla, Inc.", new BigDecimal("205.10"), "NASDAQ", null));
        }
    }
}