package com.example.stock.service;

import com.example.stock.entity.Account;
import com.example.stock.entity.OrderBook;
import com.example.stock.entity.OrderSide;
import com.example.stock.entity.OrderType;
import org.antlr.v4.runtime.ListTokenSource;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BrokerageService {

    Map<String, Account> accounts =new HashMap<>();
    Map<String, OrderBook> orderBooks = new HashMap<>();
    List<TradingObserver> observers = new ArrayList<>();

    public void addObserver(TradingObserver observer){
        observers.add(observer);
    }

    public void addAccount(Account account){
        accounts.put(account.getaccountId(),account);
    }

    public OrderBook bookFor(String symbol){
        orderBooks.put(symbol,new OrderBook(symbol));
        return orderBooks.get(symbol);
    }

    public OrderExecutionStrategy strategyFor(OrderType type){
        if(type == OrderType.LIMIT){
            return new LimitOrderStrategy();
        }
        else
            return new MarketOrderExecutionStrategy();
    }

    public void placeOrder(String accountId, String symbol, OrderSide side, OrderType type, double price, int quantity){

    }

}
