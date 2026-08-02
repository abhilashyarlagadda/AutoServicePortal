package model;

/**
 * Car IS-A Vehicle (Inheritance).
 */
public class Car extends Vehicle {

    private int numberOfDoors;
    private String fuelType;

    public Car() {
        super();
    }

    public Car(int vehicleId, String vehicleNumber, String brand, String fuelType) {
        super(vehicleId, vehicleNumber, brand);
        this.fuelType = fuelType;
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    public void setNumberOfDoors(int numberOfDoors) {
        this.numberOfDoors = numberOfDoors;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    @Override
    public String getVehicleType() {
        return "Car";
    }

    // Method Overriding (Polymorphism)
   
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Fuel Type : " + fuelType);
    }

   
}
