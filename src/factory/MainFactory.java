package factory;

public class MainFactory {
    public static void main(String[] args) {
        TransportFactory carFactory = new CarFactory();
        TransportFactory planeFactory = new PlaneFactory();

        Transport car = carFactory.createTransport();
        Transport plane = planeFactory.createTransport();

        System.out.println(car);
        car.deliver();

        System.out.println(plane);
        plane.deliver();
    }
}
