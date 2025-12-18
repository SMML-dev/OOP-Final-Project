CREATE DATABASE IF NOT EXISTS fleet_db;
USE fleet_db;

CREATE TABLE IF NOT EXISTS vehicles (
    license_plate VARCHAR(20) PRIMARY KEY,
    model VARCHAR(100) NOT NULL,
    type VARCHAR(20) NOT NULL,
    fuel_level DOUBLE NOT NULL,
    load_capacity DOUBLE DEFAULT 0.0
);

-- Sample Data --
INSERT INTO vehicles (license_plate, model, type, fuel_level, load_capacity) VALUES 
('ABC-123', 'Toyota Camry', 'Car', 85.5, 0.0),
('XYZ-987', 'Ford F-150', 'Truck', 60.0, 5.5),
('EV-2024', 'Tesla Model 3', 'Car', 92.0, 0.0),
('HAUL-55', 'Volvo VNL', 'Truck', 45.0, 20.0),
('DLV-001', 'Mercedes Sprinter', 'Truck', 78.5, 3.5);
