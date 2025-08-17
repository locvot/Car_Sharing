package carsharing.dao.impl;

import carsharing.dao.CustomerDao;
import carsharing.model.Company;
import carsharing.model.Customer;
import carsharing.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDaoImpl implements CustomerDao {
    private static final String GET_ALL_CUSTOMERS = "SELECT * FROM CUSTOMER ORDER BY ID";
    private static final String CREATE_CUSTOMER = "INSERT INTO CUSTOMER (NAME) VALUES (?)";
    private static final String UPDATE_CUSTOMER_RENTAL = "UPDATE CUSTOMER SET RENTED_CAR_ID = ? WHERE ID = ?";
    private static final String GET_CUSTOMER_BY_ID = "SELECT * FROM CUSTOMER WHERE ID = ?";

    @Override
    public List<Customer> getAllCustomers() {
        List<Customer> customers = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(GET_ALL_CUSTOMERS);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Integer rentedCarId = (Integer) rs.getObject("RENTED_CAR_ID");
                customers.add(new Customer(rs.getInt("ID"), rs.getString("NAME"), rentedCarId));
            }
        } catch (SQLException e) {}
        return customers;
    }

    @Override
    public void createCustomer(String name) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(CREATE_CUSTOMER)) {
            pstmt.setString(1, name);
            pstmt.executeUpdate();
            System.out.println("The customer was added!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateCustomer(Customer customer) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(UPDATE_CUSTOMER_RENTAL)) {
            if (customer.getRentedCarId() == null) {
                pstmt.setNull(1, Types.INTEGER);
            } else {
                pstmt.setInt(1, customer.getRentedCarId());
            }
            pstmt.setInt(2, customer.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Customer getCustomerById(int id) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(GET_CUSTOMER_BY_ID)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                Integer rentedCarId = (Integer) rs.getObject("RENTED_CAR_ID");
                return new Customer(rs.getInt("ID"), rs.getString("NAME"), rentedCarId);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
