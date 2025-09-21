package abstractfactory;

public class ToyotaBrakeSystem implements IBrakeSystem {
    @Override
    public void apply() {
        System.out.println("Anti-lock Braking System");
    }

    @Override
    public String getBrand() {
        return "Toyota";
    }
}
