package com.example.stock.service;

import com.example.stock.entity.Order;
import com.example.stock.entity.Trade;

public class ConsoleTradingObserver implements TradingObserver{
    public void onOrderPlaced(Order order) {
        System.out.println("Order " + order.getOrderId() + " placed: " + order.getSide() + " " + order.getRemainingQuantity() + " " + order.getSymbol());
    }

    public void onOrderExecuted(Trade trade) {
        System.out.println("Trade " + trade.getTradeId() + " executed: " + trade.getQuantity() + " shares at " + trade.getPrice());
    }

    public void onOrderRejected(String accountId, String reason) {
        System.out.println("Order rejected for account " + accountId + ": " + reason);
    }
}
