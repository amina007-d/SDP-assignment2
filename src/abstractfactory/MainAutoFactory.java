package abstractfactory;

public class MainAutoFactory {
public static void main(String[] args) {
    AutoPartsFactory factory = new TeslaFactory();

    IEngine engine = factory.createEngine();
    IBrakeSystem brakes = factory.createBrakeSystem();

    System.out.println(engine.getBrand());
    engine.start();
    brakes.apply();
}
}