package service;

import model.Customer;
import exception.CustomerNotFoundException;

import java.util.HashMap;
import java.util.Map;

public class CustomerService {

    private Map<Integer, Customer> customers;

    public CustomerService() {
        customers = new HashMap<>();
    }

    public void addCustomer(Customer customer) {
        customers.put(customer.getCustomerId(), customer);
        System.out.println("Customer Name: " + customer.getName());
    }

    // Search by customer ID
    public Customer searchCustomer(int customerId) throws CustomerNotFoundException {
        Customer customer = customers.get(customerId);

        if (customer != null) {
            return customer;
        }

        throw new CustomerNotFoundException(
                "Customer not found with ID: " + customerId
        );
    }

    // Search by phone number
    public Customer searchCustomer(String phone) throws CustomerNotFoundException {
        for (Customer c : customers.values()) {
            if (c.getPhone().equals(phone)) {
                return c;
            }
        }

        throw new CustomerNotFoundException(
                "Customer not found with phone: " + phone
        );
    }

    public Map<Integer, Customer> getAllCustomers() {
        return customers;
    }

    public void listAllCustomers() {
        if (customers.isEmpty()) {
            System.out.println("No customers registered.");
            return;
        }

        for (Customer c : customers.values()) {
            c.displayDetails();
            System.out.println("-----------------------------");
        }
    }
}