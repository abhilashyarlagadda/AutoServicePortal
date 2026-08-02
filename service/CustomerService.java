package service;

import model.Customer;
import exception.CustomerNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class CustomerService {

    private List<Customer> customers;

    public CustomerService() {
        customers = new ArrayList<>();
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
        System.out.println("Customer Name: " + customer.getName());
    }

    // Method Overloading: search by id
    public Customer searchCustomer(int customerId) throws CustomerNotFoundException {
        for (Customer c : customers) {
            if (c.getCustomerId() == customerId) {
                return c;
            }
        }
        throw new CustomerNotFoundException("Customer not found with ID: " + customerId);
    }

    // Method Overloading: search by phone number
    public Customer searchCustomer(String phone) throws CustomerNotFoundException {
        for (Customer c : customers) {
            if (c.getPhone().equals(phone)) {
                return c;
            }
        }
        throw new CustomerNotFoundException("Customer not found with phone: " + phone);
    }

    public List<Customer> getAllCustomers() {
        return customers;
    }

    public void listAllCustomers() {
        if (customers.isEmpty()) {
            System.out.println("No customers registered.");
            return;
        }
        for (Customer c : customers) {
            c.displayDetails();
            System.out.println("-----------------------------");
        }
    }
}
