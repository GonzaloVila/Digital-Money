package com.digitalmoney.apiusers.pkg.exceptions;

public class UnprocessableEntityException extends Exception {
    public UnprocessableEntityException(String message) {
        super(message == null? "unprocessable entity, check your body content" : message);
    }
}
