package abstractfactory;

public class TeslaEngine implements IEngine {
    @Override
    public void start() {
        System.out.println("Electric motor");
    }

    @Override
    public String getBrand() {
        return "Tesla";
    }
}
