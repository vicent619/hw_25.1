package app.transport.impl;

import app.transport.Transport;

public class Plane implements Transport {
    @Override
    public void move() {
        System.out.println("Plane is moving...");
    }
}
