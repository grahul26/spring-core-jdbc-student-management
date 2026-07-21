package com.day11.spring.xml;

public class Car {

	private String brand;
    private Engine engine;

    // Default Constructor
    public Car() {
        System.out.println("Car object created.");
    }

    // Constructor Injection
    public Car(Engine engine) {
        this.engine = engine;
    }

    // Setter Injection
    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public void display() {

        System.out.println("Car Brand : " + brand);

        if (engine != null) {
            engine.start();
        }
    }

    public void init() {
        System.out.println("Car initialized.");
    }

    public void destroy() {
        System.out.println("Car destroyed.");
    }

}
