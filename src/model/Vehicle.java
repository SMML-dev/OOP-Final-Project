package model;

public abstract class Vehicle {
    private String licensePlate;
    private String model;
    private double fuelLevel;

    public Vehicle(String licensePlate, String model) {
        this.licensePlate = licensePlate;
        this.model = model;
        this.fuelLevel = 100.0;
    }

    public abstract String getVehicleType();

    public String getLicensePlate() {
        return licensePlate;
    }

    public String getModel() {
        return model;
    }

    public double getFuelLevel() {
        return fuelLevel;
    }

    public void setFuelLevel(double fuelLevel) {
        this.fuelLevel = fuelLevel;
    }

    public void consumeFuel(double amount) {
        if (amount > 0 && fuelLevel >= amount) {
            fuelLevel -= amount;
        }
    }

    @Override
    public String toString() {
        return getVehicleType() + ": " + model + " [" + licensePlate + "] - Fuel: " + String.format("%.1f", fuelLevel)
                + "%";
    }
}
