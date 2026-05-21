package com.example.ex05.exception;
public class HighRiskException extends RuntimeException {
    public HighRiskException(String message) { super(message); }
}