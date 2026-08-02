package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Customer HAS-A list of Vehicles (Composition).
 */
public class Customer {

    private int customerId;
    private String name;
    private String phone;
    private List<Vehicle> vehicles;

    public Customer() {
        this.vehicles = new ArrayList<>();
    }

    public Customer(int customerId, String name, String phone) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
        this.vehicles = new ArrayList<>();
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public void displayDetails() {
        System.out.println("Customer ID  : " + customerId);
        System.out.println("Name         : " + name);
        System.out.println("Phone        : " + phone);
        System.out.println("Vehicles Owned: " + vehicles.size());
        for (Vehicle v : vehicles) {
            System.out.println("   -> " + v.getVehicleNumber() + " (" + v.getVehicleType() + ")");
        }
    }

    @Override
    public String toString() {
        return "Customer{id=" + customerId + ", name='" + name + "', phone='" + phone + "'}";
    }
}
