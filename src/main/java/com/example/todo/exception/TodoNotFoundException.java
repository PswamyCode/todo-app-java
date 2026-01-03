package com.example.todo.exception;

/**
 * Exception thrown when a Todo entity is not found in the system.
 */
public class TodoNotFoundException extends RuntimeException {

    public TodoNotFoundException(String message) {
        super(message);
    }

    public TodoNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}

