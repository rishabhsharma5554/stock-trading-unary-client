package com.rishabhtech.service;

import com.rishabhtech.grpc.stock_trading.StockRequest;
import com.rishabhtech.grpc.stock_trading.StockResponse;
import com.rishabhtech.grpc.stock_trading.StockTradingServiceGrpc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.grpc.client.ImportGrpcClients;
import org.springframework.grpc.server.advice.GrpcAdvice;
import org.springframework.stereotype.Service;


@Service
@GrpcAdvice
@ImportGrpcClients(target = "stock-trader-server", types = StockTradingServiceGrpc.StockTradingServiceBlockingStub.class)
public class StockServiceClient {

    @Autowired
    private StockTradingServiceGrpc.StockTradingServiceBlockingStub stockTradingServiceBlockingStub;

    public StockResponse getStockPrice(String stockSymbol) {
        StockRequest request = StockRequest.newBuilder()
                .setStockSymbol(stockSymbol)
                .build();

        return stockTradingServiceBlockingStub.getStockPrice(request);
    }
}