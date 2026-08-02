package model;

public class Mechanic {

    private int mechanicId;
    private String name;
    private String specialization;

    public Mechanic() {
    }

    public Mechanic(int mechanicId, String name, String specialization) {
        this.mechanicId = mechanicId;
        this.name = name;
        this.specialization = specialization;
    }

    public int getMechanicId() {
        return mechanicId;
    }

    public void setMechanicId(int mechanicId) {
        this.mechanicId = mechanicId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public void displayDetails() {
        System.out.println("Mechanic ID  : " + mechanicId);
        System.out.println("Name         : " + name);
        System.out.println("Specialty    : " + specialization);
    }

    @Override
    public String toString() {
        return "Mechanic{id=" + mechanicId + ", name='" + name +
                "', specialization='" + specialization + "'}";
    }
}
