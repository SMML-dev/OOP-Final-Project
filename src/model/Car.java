package model;

public class Car extends Vehicle {
    public Car(String licensePlate, String model) {
        super(licensePlate, model);
    }

    @Override
    public String getVehicleType() {
        return "Car";
    }
}
