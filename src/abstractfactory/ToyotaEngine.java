package abstractfactory;

public class ToyotaEngine implements IEngine {
    @Override
    public void start() {
        System.out.println("Dynamic Force Engines");
    }

    @Override
    public String getBrand() {
        return "Toyota";
    }
}
