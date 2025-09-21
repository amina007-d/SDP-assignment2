package abstractfactory;

public interface AutoPartsFactory {
    IEngine createEngine();
    IBrakeSystem createBrakeSystem();
}
