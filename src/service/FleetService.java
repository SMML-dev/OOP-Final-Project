package service;

import model.Vehicle;
import java.util.List;

public interface FleetService {
    void addVehicle(Vehicle vehicle);

    void removeVehicle(String licensePlate);

    List<Vehicle> getAllVehicles();

    Vehicle findVehicle(String licensePlate);
}
