package com.example.app;

import com.example.core.GreetingService;

public class App {
    private final GreetingService greetingService;

    public App(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    public String run(String[] args) {
        String name = (args != null && args.length > 0) ? args[0] : null;
        return greetingService.greet(name).formatted();
    }

    public static void main(String[] args) {
        App app = new App(new GreetingService());
        System.out.println(app.run(args));
    }
}
