package com.example.ol.Exceptions;

public class EventNotOpenException extends RuntimeException {
    public EventNotOpenException(String message) {
        super(message);
    }
}
