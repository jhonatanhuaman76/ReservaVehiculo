package com.adrieldev.application.exception;

public class ErrorNegocio extends RuntimeException{
    public ErrorNegocio(String message) {
        super(message);
    }
}
