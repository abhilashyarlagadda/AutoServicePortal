package service;

import java.util.ArrayList;
import java.util.List;

import model.Bill;

public class BillingService {

    private List<Bill> bills = new ArrayList<>();
    private int nextBillId = 1;

    public void generateBill(int requestId, String serviceType) {

        double amount = 0;

        if(serviceType.equalsIgnoreCase("Oil Change")) {
            amount = 1000;
        }
        else if(serviceType.equalsIgnoreCase("General Service")) {
            amount = 2000;
        }
        else if(serviceType.equalsIgnoreCase("Engine Repair")) {
            amount = 5000;
        }
        else {
            amount = 500;
        }

        Bill bill = new Bill(nextBillId++, requestId, amount);

        bills.add(bill);

        System.out.println("Bill Generated Successfully.");
    }

    public void viewBills() {

        if (bills.isEmpty()) {
            System.out.println("No Bills Found.");
            return;
        }

        for (Bill bill : bills) {
            bill.displayDetails();
            System.out.println("----------------------");
        }
    }
}