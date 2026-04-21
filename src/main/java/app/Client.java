package app;

import app.factory.impl.CarFactory;
import app.factory.impl.PlaneFactory;
import app.factory.TransportFactory;
import app.transport.Transport;

public class Client {
    public void run() {
        TransportFactory carFactory = new CarFactory();
        TransportFactory planeFactory = new PlaneFactory();

        Transport car = carFactory.createTransport();
        Transport plane = planeFactory.createTransport();

        car.move();
        plane.move();
    }
}
