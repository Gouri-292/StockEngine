package com.example.stock.service;

import com.example.stock.entity.Order;

public interface OrderExecutionStrategy {

    void priceAccepted(Order order, double restingPrice);
    boolean restsInBookIfUnfilled();
}
