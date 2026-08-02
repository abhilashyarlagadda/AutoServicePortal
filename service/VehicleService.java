package service;

import java.util.ArrayList;
import java.util.List;

import exception.VehicleNotFoundException;
import model.Vehicle;

public class VehicleService {

    private List<Vehicle> vehicles = new ArrayList<>();

    public void addVehicle(Vehicle vehicle) {

        vehicles.add(vehicle);
        System.out.println("Vehicle Added Successfully.");

    }

    // Method Overloading - Search by Vehicle Number
    public Vehicle searchVehicle(String vehicleNumber)
            throws VehicleNotFoundException {

        for (Vehicle vehicle : vehicles) {

            if (vehicle.getVehicleNumber().equalsIgnoreCase(vehicleNumber)) {
                return vehicle;
            }

        }

        throw new VehicleNotFoundException("Vehicle Not Found.");

    }

    // Method Overloading - Search by Vehicle ID
    public Vehicle searchVehicle(int vehicleId)
            throws VehicleNotFoundException {

        for (Vehicle vehicle : vehicles) {

            if (vehicle.getVehicleId() == vehicleId) {
                return vehicle;
            }

        }

        throw new VehicleNotFoundException("Vehicle Not Found.");

    }

    public void viewVehicles() {

        if (vehicles.isEmpty()) {

            System.out.println("No Vehicles Found.");
            return;

        }

        for (Vehicle vehicle : vehicles) {

            vehicle.displayDetails();
            System.out.println("-------------------------");

        }

    }

    public List<Vehicle> getAllVehicles() {
        return vehicles;
    }

}