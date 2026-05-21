package com.example.ex05.exception;
public class InvalidAmountException extends RuntimeException {
    public InvalidAmountException(String message) { super(message); }
}