package com.example.client;

import com.example.service.Greeter;

public class MainApp {
    public static void main(String[] args) {
        Greeter greeter = new Greeter();
        System.out.println(greeter.greet("Java"));
    }
}
