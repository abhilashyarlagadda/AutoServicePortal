package model;

public class Bill {

    private int billId;
    private int requestId;
    private double amount;

    public Bill(int billId, int requestId, double amount) {

        this.billId = billId;
        this.requestId = requestId;
        this.amount = amount;

    }
    public void displayDetails() {
        System.out.println("Bill ID : " + billId);
        System.out.println("Request ID : " + requestId);
        System.out.println("Amount : ₹" + amount);
    }
}