package com.stockwatchlist;

import com.stockwatchlist.service.Stockservice;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class StockWatchlistApplication {

    public static void main(String[] args) {
        SpringApplication.run(StockWatchlistApplication.class, args);
    }

    @Bean
    public CommandLineRunner initData(Stockservice stockService) {
        return args -> {
            // Automatically creates and saves mock stocks if the table is empty
            stockService.initializeMockStocks();
            System.out.println("--- Mock stocks initialized! Ready at http://localhost:8083/users/register ---");
        };
    }
}