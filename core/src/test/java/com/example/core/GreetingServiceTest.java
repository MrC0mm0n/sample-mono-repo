package com.example.core;

import com.example.common.Greeting;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GreetingServiceTest {
    private final GreetingService service = new GreetingService();

    @Test
    void greetsProvidedName() {
        Greeting greeting = service.greet("Alice");
        assertEquals("Hello, Alice!", greeting.formatted());
    }

    @Test
    void defaultsToWorldWhenBlank() {
        Greeting greeting = service.greet("   ");
        assertEquals("Hello, World!", greeting.formatted());
    }
}
