package service;

import model.Car;
import model.Truck;
import model.Vehicle;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FleetManager implements FleetService {
    private List<Vehicle> fleet;

    public FleetManager() {
        this.fleet = new ArrayList<>();
        loadFromDatabase();
    }

    @Override
    public void addVehicle(Vehicle vehicle) {
        if (vehicle != null) {
            fleet.add(vehicle);
            saveToDatabase(vehicle);
            System.out.println("LOG: Vehicle added to DB: " + vehicle.getLicensePlate());
        }
    }

    @Override
    public void removeVehicle(String licensePlate) {
        fleet.removeIf(v -> v.getLicensePlate().equals(licensePlate));
        deleteFromDatabase(licensePlate);
        System.out.println("LOG: Vehicle removed from DB: " + licensePlate);
    }

    @Override
    public List<Vehicle> getAllVehicles() {
        return new ArrayList<>(fleet);
    }

    @Override
    public Vehicle findVehicle(String licensePlate) {
        for (Vehicle v : fleet) {
            if (v.getLicensePlate().equalsIgnoreCase(licensePlate)) {
                return v;
            }
        }
        return null;
    }

    // --- JDBC Helper Methods ---

    private void loadFromDatabase() {
        String query = "SELECT * FROM vehicles";
        try (Connection conn = DatabaseConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                String type = rs.getString("type");
                String plate = rs.getString("license_plate");
                String model = rs.getString("model");
                double fuel = rs.getDouble("fuel_level");
                double capacity = rs.getDouble("load_capacity");

                Vehicle v;
                if ("Car".equalsIgnoreCase(type)) {
                    v = new Car(plate, model);
                } else {
                    v = new Truck(plate, model, capacity);
                }
                v.setFuelLevel(fuel);
                fleet.add(v);
            }
        } catch (SQLException e) {
            System.err.println("DB Load Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void saveToDatabase(Vehicle v) {
        String query = "INSERT INTO vehicles (license_plate, model, type, fuel_level, load_capacity) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, v.getLicensePlate());
            pstmt.setString(2, v.getModel());

            if (v instanceof Car) {
                pstmt.setString(3, "Car");
                pstmt.setDouble(5, 0.0);
            } else {
                pstmt.setString(3, "Truck");
                pstmt.setDouble(5, ((Truck) v).getLoadCapacity());
            }

            pstmt.setDouble(4, v.getFuelLevel());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("DB Save Error: " + e.getMessage());
        }
    }

    private void deleteFromDatabase(String licensePlate) {
        String query = "DELETE FROM vehicles WHERE license_plate = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, licensePlate);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("DB Delete Error: " + e.getMessage());
        }
    }
}
