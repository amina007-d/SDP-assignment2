package abstractfactory;

public class ToyotaFactory implements AutoPartsFactory {
    @Override
    public IEngine createEngine() {
        return new ToyotaEngine();
    }

    @Override
    public IBrakeSystem createBrakeSystem() {
        return new ToyotaBrakeSystem();
    }
}
