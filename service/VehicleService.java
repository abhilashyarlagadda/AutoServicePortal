package service;

import java.util.HashMap;
import java.util.Map;

import exception.VehicleNotFoundException;
import model.Vehicle;

public class VehicleService {

    // Vehicle ID -> Vehicle
    private Map<Integer, Vehicle> vehiclesById = new HashMap<>();

    // Vehicle Number -> Vehicle
    private Map<String, Vehicle> vehiclesByNumber = new HashMap<>();

    public void addVehicle(Vehicle vehicle) {

        vehiclesById.put(vehicle.getVehicleId(), vehicle);
        vehiclesByNumber.put(vehicle.getVehicleNumber().toLowerCase(), vehicle);

        System.out.println("Vehicle Added Successfully.");
    }

    // Method Overloading - Search by Vehicle Number
    public Vehicle searchVehicle(String vehicleNumber)
            throws VehicleNotFoundException {

        Vehicle vehicle = vehiclesByNumber.get(vehicleNumber.toLowerCase());

        if (vehicle != null) {
            return vehicle;
        }

        throw new VehicleNotFoundException("Vehicle Not Found.");
    }

    // Method Overloading - Search by Vehicle ID
    public Vehicle searchVehicle(int vehicleId)
            throws VehicleNotFoundException {

        Vehicle vehicle = vehiclesById.get(vehicleId);

        if (vehicle != null) {
            return vehicle;
        }

        throw new VehicleNotFoundException("Vehicle Not Found.");
    }

    public void viewVehicles() {

        if (vehiclesById.isEmpty()) {
            System.out.println("No Vehicles Found.");
            return;
        }

        for (Vehicle vehicle : vehiclesById.values()) {

            vehicle.displayDetails();
            System.out.println("-------------------------");
        }
    }

    public Map<Integer, Vehicle> getAllVehicles() {
        return vehiclesById;
    }
}