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
    private List<String> buyOrders = new ArrayList<>();

    @ElementCollection
    @CollectionTable(
            name = "account_watchlist",
            joinColumns = @JoinColumn(name = "account_id")
    )
    @Column(name = "symbol")
    private List<String> sellOrders = new ArrayList<>();

}
