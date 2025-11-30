package com.example.supermercado.exceptions;

public class NotFoundByIdException extends RuntimeException {
    public NotFoundByIdException(String message) {
        super("Recurso no encontrado: "+ message);
    }
}
