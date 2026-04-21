package app.transport.impl;

import app.transport.Transport;

public class Car implements Transport {
    @Override
    public void move() {
        System.out.println("Car is moving...");
    }
}
