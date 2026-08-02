package model;

/**
 * Abstract base class for all vehicle types.
 * Demonstrates: Classes/Objects, Encapsulation, Inheritance base, Abstraction.
 */
public abstract class Vehicle {

    private int vehicleId;
    private String vehicleNumber;
    private String brand;
   

    // Default constructor
    public Vehicle() {
    }

    // Parameterized constructor
    public Vehicle(int vehicleId, String vehicleNumber, String brand) {
        this.vehicleId = vehicleId;
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        
    }

    // ---- Getters and Setters (Encapsulation) ----
    public int getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    

    // Abstract method - forces subclasses to define their own type (Abstraction)
    public abstract String getVehicleType();

    // Can be overridden by subclasses (Polymorphism - Method Overriding)
    public void displayDetails() {
        System.out.println("Vehicle ID   : " + vehicleId);
        System.out.println("Vehicle No.  : " + vehicleNumber);
        System.out.println("Brand        : " + brand);
  
        System.out.println("Type         : " + getVehicleType());
    }

    @Override
    public String toString() {
        return "Vehicle{id=" + vehicleId + ", number='" + vehicleNumber +
                "', brand='" + brand + "'}";
    }
}
