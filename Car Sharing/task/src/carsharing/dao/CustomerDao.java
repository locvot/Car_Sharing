package carsharing.dao;

import carsharing.model.Customer;

import java.util.List;

public interface CustomerDao {
    List<Customer> getAllCustomers();
    void createCustomer(String name);
    void updateCustomer(Customer customer);
    Customer getCustomerById(int id);
}
