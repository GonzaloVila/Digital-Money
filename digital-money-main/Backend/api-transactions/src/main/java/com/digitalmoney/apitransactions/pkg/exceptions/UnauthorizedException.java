package com.digitalmoney.apitransactions.pkg.exceptions;

public class UnauthorizedException extends Exception{
    public UnauthorizedException(String message) {
        super(message);
    }
}