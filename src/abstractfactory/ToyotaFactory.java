package abstractfactory;

public class ToyotaFactory implements AutoPartsFactory {
    @Override
    public Engine createEngine() {
        return new ToyotaEngine();
    }

    @Override
    public IBrakeSystem createBrakeSystem() {
        return new ToyotaBrakeSystem();
    }
}
