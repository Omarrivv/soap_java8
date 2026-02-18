package com.example.rest.exception;

/**
 * Excepción para recursos duplicados
 */
public class DuplicateResourceException extends RuntimeException {

    public DuplicateResourceException(String message) {
        super(message);
    }

    public DuplicateResourceException(String message, Throwable cause) {
        super(message, cause);
    }

    public static DuplicateResourceException email(String email) {
        return new DuplicateResourceException("Ya existe una persona con el email: " + email);
    }
}