package service;

import java.util.HashMap;
import java.util.Map;

import model.Bill;

public class BillingService {

    private Map<Integer, Bill> bills = new HashMap<>();
    private int nextBillId = 1;

    public void generateBill(int requestId, String serviceType) {

        double amount = 0;

        if (serviceType.equalsIgnoreCase("Oil Change")) {
            amount = 1000;
        }
        else if (serviceType.equalsIgnoreCase("General Service")) {
            amount = 2000;
        }
        else if (serviceType.equalsIgnoreCase("Engine Repair")) {
            amount = 5000;
        }
        else {
            amount = 500;
        }

        int billId = nextBillId++;

        Bill bill = new Bill(billId, requestId, amount);

        bills.put(billId, bill);

        System.out.println("Bill Generated Successfully.");
    }

    public void viewBills() {

        if (bills.isEmpty()) {
            System.out.println("No Bills Found.");
            return;
        }

        for (Bill bill : bills.values()) {
            bill.displayDetails();
            System.out.println("----------------------");
        }
    }
}