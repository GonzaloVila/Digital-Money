package com.digitalmoney.apitransactions.pkg.exceptions;

public class DebinException extends Exception {
    public DebinException(String message) {
        super(message == null ? "you need a valid debit card" : message);
    }
}