package com.example.app;

import com.example.core.GreetingService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest {
    @Test
    void runsWithArgument() {
        App app = new App(new GreetingService());
        assertEquals("Hello, Developer!", app.run(new String[]{"Developer"}));
    }

    @Test
    void runsWithoutArguments() {
        App app = new App(new GreetingService());
        assertEquals("Hello, World!", app.run(new String[0]));
    }
}
