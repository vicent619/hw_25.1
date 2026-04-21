package app.factory.impl;

import app.factory.TransportFactory;
import app.transport.impl.Car;
import app.transport.Transport;

public class CarFactory extends TransportFactory {
    @Override
    public Transport createTransport() {
        return new Car();
    }
}
