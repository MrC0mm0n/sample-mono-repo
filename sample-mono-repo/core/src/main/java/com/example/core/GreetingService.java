package com.example.core;

import com.example.common.Greeting;

public class GreetingService {
    private static final String DEFAULT_RECIPIENT = "World";

    public Greeting greet(String name) {
        String recipient = (name == null || name.isBlank()) ? DEFAULT_RECIPIENT : name.trim();
        return new Greeting(recipient, "Hello");
    }
}
