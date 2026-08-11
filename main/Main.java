package main;

import java.util.Scanner;

import exception.VehicleNotFoundException;
import model.*;
import service.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static CustomerService customerService = new CustomerService();
    static VehicleService vehicleService = new VehicleService();
    static MechanicService mechanicService = new MechanicService();
    static ServiceRequestService requestService = new ServiceRequestService();
    static BillingService billingService = new BillingService();

    static int customerId = 1;
    static int vehicleId = 1;
    static int mechanicId = 1;
    static int requestId = 1;

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== AutoService Portal =====");
            System.out.println("1. Add Customer");
            System.out.println("2. Add Vehicle");
            System.out.println("3. Add Mechanic");
            System.out.println("4. Create Service Request");
            System.out.println("5. View Services");
            System.out.println("6. Complete Service");
            System.out.println("7. Generate Bill");
            System.out.println("8. View Bills");
            System.out.println("9. Search Vehicle");
            System.out.println("10. View Vehicles");
            System.out.println("0. Exit");

            System.out.print("Enter Choice : ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addCustomer();
                    break;

                case 2:
                    addVehicle();
                    break;

                case 3:
                    addMechanic();
                    break;

                case 4:
                    createServiceRequest();
                    break;

                case 5:
                    requestService.viewRequests();
                    break;

                case 6:
                    completeService();
                    break;

                case 7:
                    generateBill();
                    break;

                case 8:
                    viewBills();
                    break;

                case 9:
                    searchVehicle();
                    break;

                case 10:
                    viewVehicles();
                    break;

                case 0:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 0);

        sc.close();
    }

    // Add Customer
    static void addCustomer() {

        System.out.print("Enter Customer Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Phone Number : ");
        String phone = sc.nextLine();

        Customer customer = new Customer(customerId++, name, phone);

        customerService.addCustomer(customer);

        System.out.println("Customer Added Successfully.");
    }

    // Add Vehicle
    static void addVehicle() {

        System.out.print("Enter Vehicle Type (Car/Bike): ");
        String type = sc.nextLine();

        System.out.print("Enter Vehicle Number: ");
        String number = sc.nextLine();

        System.out.print("Enter Vehicle Name: ");
        String name = sc.nextLine();

        if (type.equalsIgnoreCase("Car")) {

            System.out.print("Enter Fuel Type: ");
            String fuelType = sc.nextLine();

            System.out.print("Enter Brand: ");
            String brand = sc.nextLine();

            Car car = new Car(
                    vehicleId++,
                    number,
                    brand,
                    fuelType
            );

            vehicleService.addVehicle(car);

        } else if (type.equalsIgnoreCase("Bike")) {

            System.out.print("Enter Engine CC: ");
            int engineCC = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Brand: ");
            String brand = sc.nextLine();

            Bike bike = new Bike(
                    vehicleId++,
                    number,
                    brand,
                    engineCC
            );

            vehicleService.addVehicle(bike);

        } else {

            System.out.println("Invalid Vehicle Type");
            return;
        }

        System.out.println("Vehicle Added Successfully.");
    }

    // View Vehicles
    static void viewVehicles() {
        vehicleService.viewVehicles();
    }

    // Add Mechanic
    static void addMechanic() {

        System.out.print("Enter Mechanic Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Specialization: ");
        String specialization = sc.nextLine();

        Mechanic mechanic = new Mechanic(
                mechanicId++,
                name,
                specialization
        );

        mechanicService.addMechanic(mechanic);

        System.out.println("Mechanic Added Successfully.");
    }

    // Create Service Request
    static void createServiceRequest() {

        System.out.print("Enter Customer ID: ");
        int customerId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Vehicle Number: ");
        String vehicleNumber = sc.nextLine();

        System.out.print("Enter Mechanic ID: ");
        int mechanicId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Service Type: ");
        String serviceType = sc.nextLine();

        ServiceRequest request = new ServiceRequest(
                requestId++,
                customerId,
                vehicleNumber,
                mechanicId,
                serviceType
        );

        requestService.addRequest(request);

        System.out.println("Service Request Created Successfully.");
    }

    // Complete Service
    static void completeService() {

        System.out.print("Enter Request ID: ");
        int requestId = sc.nextInt();
        sc.nextLine();

        requestService.completeRequest(requestId);
    }

    // Generate Bill
    static void generateBill() {

        System.out.print("Enter Request ID: ");
        int requestId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Service Type: ");
        String serviceType = sc.nextLine();

        billingService.generateBill(
                requestId,
                serviceType
        );
    }

    // View Bills
    static void viewBills() {
        billingService.viewBills();
    }

    // Search Vehicle
    static void searchVehicle() {

        System.out.println("1. Search by Vehicle Number");
        System.out.println("2. Search by Vehicle ID");

        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        try {

            if (choice == 1) {

                System.out.print("Enter Vehicle Number: ");
                String number = sc.nextLine();

                Vehicle vehicle = vehicleService.searchVehicle(number);

                vehicle.displayDetails();

            } else if (choice == 2) {

                System.out.print("Enter Vehicle ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                Vehicle vehicle = vehicleService.searchVehicle(id);

                vehicle.displayDetails();

            } else {

                System.out.println("Invalid Choice.");
            }

        } catch (VehicleNotFoundException e) {

            System.out.println(e.getMessage());
        }
    }
}