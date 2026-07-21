package com.day11.spring.annotation;

import org.springframework.stereotype.Component;

@Component
public class Engine {

    public Engine() {
        System.out.println("Engine object created.");
    }

    public void start() {
        System.out.println("Engine started.");
    }
}
