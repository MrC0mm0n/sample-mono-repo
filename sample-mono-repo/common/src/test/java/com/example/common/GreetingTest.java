package com.example.common;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GreetingTest {
    @Test
    void formatsGreeting() {
        Greeting greeting = new Greeting("World", "Hello");
        assertEquals("Hello, World!", greeting.formatted());
    }

    @Test
    void rejectsBlankRecipient() {
        assertThrows(IllegalArgumentException.class, () -> new Greeting(" ", "Hello"));
    }
}
