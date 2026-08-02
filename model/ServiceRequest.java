package model;

import interfaces.Serviceable;

public class ServiceRequest implements Serviceable {

    private int requestId;
    private int customerId;
    private String vehicleNumber;
    private String serviceType;
    private String status;
    private int mechanicId;

    public ServiceRequest(int requestId,
            int customerId,
            String vehicleNumber,
            int mechanicId,
            String serviceType) {

this.requestId = requestId;
this.customerId = customerId;
this.vehicleNumber = vehicleNumber;
this.mechanicId = mechanicId;
this.serviceType = serviceType;
this.status = "Pending";
}

    public int getRequestId() {
        return requestId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getServiceType() {
        return serviceType;
    }

    public String getStatus() {
        return status;
    }
    public int getMechanicId() {
        return mechanicId;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public void performService() {
        status = "Completed";
    }

    
    public void displayDetails() {

        System.out.println("Request ID : " + requestId);
        System.out.println("Customer ID : " + customerId);
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Mechanic ID : " + mechanicId);
        System.out.println("Service Type : " + serviceType);
        System.out.println("Status : " + status);

    }
}