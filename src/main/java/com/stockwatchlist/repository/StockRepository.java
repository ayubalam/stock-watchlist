package com.stockwatchlist.repository;

import com.stockwatchlist.model.Stock;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockRepository extends JpaRepository<Stock, Long> {
    // Standard CRUD methods are inherited from JpaRepository
}