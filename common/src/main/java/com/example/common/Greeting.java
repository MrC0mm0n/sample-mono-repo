package com.example.common;

public record Greeting(String recipient, String message) {
    public Greeting {
        if (recipient == null || recipient.isBlank()) {
            throw new IllegalArgumentException("recipient must not be blank");
        }
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("message must not be blank");
        }
    }

    public String formatted() {
        return message + ", " + recipient + "!";
    }
}
