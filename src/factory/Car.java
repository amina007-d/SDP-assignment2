package factory;

public class Car implements Transport {

    @Override
    public void deliver() {
        System.out.println("Delivering on the road.");
    }

    @Override
    public int getSpeed() {
        return 120;
    }

    @Override
    public int getCapacity() {
        return 4;
    }

    @Override
    public String getFuelType() {
        return "Petrol";
    }

    @Override
    public String toString() {
        return "Car [Speed=" + getSpeed() +
                " km/h, Capacity=" + getCapacity() +
                " seats, Fuel=" + getFuelType() + "]";
    }
}
