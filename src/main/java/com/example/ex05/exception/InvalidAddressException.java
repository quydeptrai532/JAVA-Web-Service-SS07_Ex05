package com.example.ex05.exception;
public class InvalidAddressException extends RuntimeException {
    public InvalidAddressException(String message) { super(message); }
}