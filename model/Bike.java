package model;

/**
 * Bike IS-A Vehicle (Inheritance).
 */
public class Bike extends Vehicle {

    private int engineCC;
    private boolean hasGear;

    public Bike() {
        super();
    }

    public Bike(int vehicleId, String vehicleNumber, String brand, int engineCC) {
        super(vehicleId, vehicleNumber, brand);
        this.engineCC = engineCC;
    }

    public int getEngineCC() {
        return engineCC;
    }

    public void setEngineCC(int engineCC) {
        this.engineCC = engineCC;
    }

    public boolean isHasGear() {
        return hasGear;
    }

    public void setHasGear(boolean hasGear) {
        this.hasGear = hasGear;
    }

    @Override
    public String getVehicleType() {
        return "Bike";
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Engine CC : " + engineCC);
    }

   
}
