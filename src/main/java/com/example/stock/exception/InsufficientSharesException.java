package com.example.stock.exception;

public class InsufficientSharesException extends RuntimeException {
    public InsufficientSharesException(String msg) {
        super(msg);
    }
}
