package com.example.stock.entity;

import jakarta.persistence.*;

import java.util.HashMap;
import java.util.Map;

@Entity
public class Account {
    @Id
    String accountId;
    double cashBalance;

    @ElementCollection
    @CollectionTable(
            name = "account_holdings",
            joinColumns = @JoinColumn(name = "accountId")
    )
    @MapKeyColumn(name = "symbol")
    @Column(name = "quantity")
    private Map<String,Integer> map = new HashMap<>();


    public Account() {
    }

    public Account(String accountId, double cashBalance) {
        accountId = accountId;
        this.cashBalance = cashBalance;
        // why not map ?
    }

    public Map<String, Integer> getMap() {
        return map;
    }

    public void setMap(Map<String, Integer> map) {
        this.map = map;
    }

    public double getCashBalance() {
        return cashBalance;
    }

    public void setCashBalance(double cashBalance) {
        this.cashBalance = cashBalance;
    }

    public String getaccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        accountId = accountId;
    }

    public void adjustCash(double amount) { cashBalance += amount; } //whyyyy?
    public void adjustShares(String symbol, int amount) { map.merge(symbol, amount, Integer::sum); } //whyyyyy??

    @Override
    public String toString() {
        return "Account{" +
                "AccountId='" + accountId + '\'' +
                ", cashBalance=" + cashBalance +
                ", map=" + map +
                '}';
    }
}
