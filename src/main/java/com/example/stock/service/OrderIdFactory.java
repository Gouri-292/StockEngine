package com.example.stock.service;

import java.util.UUID;

public class OrderIdFactory {

    public String nextOderId(){
        return "O"+ UUID.randomUUID();
    }
    public String nextTradeId(){
        return "T"+ UUID.randomUUID();
    }
}
