package com.day11.spring.annotation;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class Car {

    private String brand = "Toyota";

    @Autowired
    private Engine engine;

    public Car() {
        System.out.println("Car object created.");
    }

    public void display() {
        System.out.println("Car Brand : " + brand);
        engine.start();
    }
}
