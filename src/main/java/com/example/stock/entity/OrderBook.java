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

    public OrderBook(){}

    public OrderBook(String symbol) {
        this.symbol = symbol;
        this.buyOrders = buyOrders;
        this.sellOrders = sellOrders;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public List<Order> getBuyOrders() {
        return buyOrders;
    }

    public void setBuyOrders(List<Order> buyOrders) {
        this.buyOrders = buyOrders;
    }

    public List<Order> getSellOrders() {
        return sellOrders;
    }

    public void setSellOrders(List<Order> sellOrders) {
        this.sellOrders = sellOrders;
    }

    @Override
    public String toString() {
        return "OrderBook{" +
                "symbol='" + symbol + '\'' +
                ", buyOrders=" + buyOrders +
                ", sellOrders=" + sellOrders +
                '}';
    }
}
