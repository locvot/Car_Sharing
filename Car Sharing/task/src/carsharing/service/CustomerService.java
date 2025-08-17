package carsharing.service;

import carsharing.dao.CustomerDao;
import carsharing.dao.impl.CustomerDaoImpl;
import carsharing.model.Customer;

import java.util.List;

public class CustomerService {
    private final CustomerDao customerDao;

    public CustomerService(){
        this.customerDao = new CustomerDaoImpl();
    }

    public List<Customer> getAllCustomers() {
        return customerDao.getAllCustomers();
    }

    public void createCustomer(String name){
        if (name != null && !name.trim().isEmpty()){
            customerDao.createCustomer(name);
        }
    }

    public void rentCar(Customer customer, int carId) {
        Customer updatedCustomer = new Customer(customer.getId(), customer.getName(), carId);
        customerDao.updateCustomer(updatedCustomer);
    }

    public void returnCar(Customer customer) {
        Customer updatedCustomer = new Customer(customer.getId(), customer.getName(), null);
        customerDao.updateCustomer(updatedCustomer);
    }

    public Customer getCustomerById(int id) {
        return customerDao.getCustomerById(id);
    }

}
