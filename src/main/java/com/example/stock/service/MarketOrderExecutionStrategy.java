package com.example.stock.service;

import com.example.stock.entity.Order;

public class MarketOrderExecutionStrategy implements OrderExecutionStrategy{
    @Override
    public boolean priceAccepted(Order order, double restingPrice) {
        return true;
    }

    @Override
    public boolean restsInBookIfUnfilled() {
        return false;
    }
}
