package com.example.stock.service;

import com.example.stock.entity.Order;
import com.example.stock.entity.Trade;

public class ConsoleTradingObserver implements TradingObserver{
    public void onOrderPlaced(Order order) {
        System.out.println("Order placed: " + order.getOrderId());
    }

    public void onOrderExecuted(Trade trade) {
        System.out.println("Order executed: " + trade.getTradeId() + " for order: " + trade.getTradeId());
    }

    public void onOrderRejected(String AccountId, String reason) {
        System.out.println("Order rejected for account " + AccountId + ": " + reason);
    }
}
