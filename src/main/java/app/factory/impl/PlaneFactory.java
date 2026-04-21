package app.factory.impl;

import app.factory.TransportFactory;
import app.transport.impl.Plane;
import app.transport.Transport;

public class PlaneFactory extends TransportFactory {
    @Override
    public Transport createTransport() {
        return new Plane();
    }
}
