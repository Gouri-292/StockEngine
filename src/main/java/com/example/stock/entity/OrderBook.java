package com.example.stock.entity;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.JoinColumn;

import java.util.ArrayList;
import java.util.List;

public class OrderBook {
    String symbol;
    @ElementCollection
    @CollectionTable(
            name = "account_watchlist",
            joinColumns = @JoinColumn(name = "account_id")
    )
    @Column(name = "symbol")
    private List<Order> buyOrders = new ArrayList<>();

    @ElementCollection
    @CollectionTable(
            name = "account_watchlist",
            joinColumns = @JoinColumn(name = "account_id")
    )
    @Column(name = "symbol")
    private List<Order> sellOrders = new ArrayList<>();

    public Order bestAsk(){
        Order Best = null;
        for(Order o : sellOrders){
            if(o.getRemainingQuantity() > 0)
            {
                if(o.getPrice() < Best.getPrice())
                {
                    Best = o;
                }
            }
        }
        return Best;

    }

    public Order bestBid() {
        Order Best = null;
        for (Order o : buyOrders) {
            if (o.getRemainingQuantity() > 0) {
                if (o.getPrice() > Best.getPrice()) {
                    Best = o;
                }
            }
        }
        return Best;
    }

}
