package abstractfactory;

public class TeslaFactory implements AutoPartsFactory {
    @Override
    public IEngine createEngine() {
        return new TeslaEngine();
    }

    @Override
    public IBrakeSystem createBrakeSystem() {
        return new TeslaBrakeSystem();
    }
}
