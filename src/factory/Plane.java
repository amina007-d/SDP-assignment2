package factory;

public class Plane implements Transport {
    @Override
    public void deliver() {
        System.out.println("Delivering across countries");
    }

    @Override
    public int getSpeed() {
        return 900;
    }

    @Override
    public int getCapacity() {
        return 180;
    }

    @Override
    public String getFuelType() {
        return "Kerosene";
    }

    @Override
    public String toString() {
        return "Plane [Speed=" + getSpeed() +
                " km/h, Capacity=" + getCapacity() +
                " passengers, Fuel=" + getFuelType() + "]";
    }
}
