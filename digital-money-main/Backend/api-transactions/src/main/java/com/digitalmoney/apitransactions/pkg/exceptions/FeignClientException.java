package com.digitalmoney.apitransactions.pkg.exceptions;

public class FeignClientException extends Exception{
    public FeignClientException(String message) {
        super(message);
    }
}
