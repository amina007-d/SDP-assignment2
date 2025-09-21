package abstractfactory;

public class TeslaBrakeSystem implements IBrakeSystem {
    @Override
    public void apply() {
        System.out.println("Tesla Regenerative brakes.");
    }

    @Override
    public String getBrand() {
        return "Tesla";
    }
}
