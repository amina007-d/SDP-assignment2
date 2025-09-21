package abstractfactory;

public class TeslaFactory implements AutoPartsFactory {
    @Override
    public Engine createEngine() {
        return new TeslaEngine();
    }

    @Override
    public IBrakeSystem createBrakeSystem() {
        return new TeslaBrakeSystem();
    }
}
