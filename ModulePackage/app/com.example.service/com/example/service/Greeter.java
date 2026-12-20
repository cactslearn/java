package com.example.service;

import com.example.service.internal.SecretHelper;

public class Greeter {
    private final SecretHelper helper = new SecretHelper();

    public String greet(String name) {
        return helper.formatGreeting(name);
    }
}