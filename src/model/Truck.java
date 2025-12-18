package model;

public class Truck extends Vehicle {
    private double loadCapacity;

    public Truck(String licensePlate, String model, double loadCapacity) {
        super(licensePlate, model);
        this.loadCapacity = loadCapacity;
    }

    @Override
    public String getVehicleType() {
        return "Truck (Load: " + loadCapacity + "T)";
    }

    public double getLoadCapacity() {
        return loadCapacity;
    }
}
