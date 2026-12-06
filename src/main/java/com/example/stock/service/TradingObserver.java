package com.example.stock.service;

import com.example.stock.entity.Order;
import com.example.stock.entity.Trade;

public interface TradingObserver {
    void onOrderPlaced(Order order);
    void onOrderExecuted(Trade trade);
    void onOrderRejected(String AccountId, String reason);
}
