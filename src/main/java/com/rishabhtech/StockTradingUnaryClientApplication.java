package com.rishabhtech;

import com.rishabhtech.service.StockServiceClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class StockTradingUnaryClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(StockTradingUnaryClientApplication.class, args);
    }

    @Bean
    CommandLineRunner runner(StockServiceClient stockServiceClient) {
        return args -> {
            var response = stockServiceClient.getStockPrice("AAPL");
            System.out.println("Stock Symbol: " + response.getStockSymbol());
            System.out.println("Price: " + response.getPrice());
            System.out.println("Timestamp: " + response.getTimestamp());
        };
    }
}
