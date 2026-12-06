package com.example.stock.service;

import com.example.stock.entity.Order;
import com.example.stock.entity.OrderSide;

public class LimitOrderStrategy implements OrderExecutionStrategy {
    @Override
    public boolean priceAccepted(Order order, double restingPrice) {
        if(order.getSide()== OrderSide.BUY)
        {
            if(order.getPrice() <= restingPrice){
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean restsInBookIfUnfilled() {
        return true;
    }
}
