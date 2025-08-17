package carsharing.dao.impl;

import carsharing.dao.CarDao;
import carsharing.model.Car;
import carsharing.model.Company;
import carsharing.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CarDaoImpl implements CarDao {
    private static final String GET_CARS_BY_COMPANY = "SELECT * FROM CAR WHERE COMPANY_ID = ? ORDER BY ID";
    private static final String CREATE_CAR = "INSERT INTO CAR (NAME, COMPANY_ID) VALUES (?, ?)";
    private static final String GET_AVAILABLE_CARS = "SELECT * FROM CAR WHERE COMPANY_ID = ? " +
            "AND ID NOT IN (SELECT RENTED_CAR_ID FROM CUSTOMER WHERE RENTED_CAR_ID IS NOT NULL)";
    private static final String GET_CAR_BY_ID = "SELECT * FROM CAR WHERE ID = ?";
    private static final String GET_COMPANY_BY_CAR_ID = "SELECT T2.* FROM CAR T1 JOIN COMPANY T2 ON " +
            "T1.COMPANY_ID = T2.ID WHERE T1.ID = ?";


    @Override
    public List<Car> getCarsByCompanyId(int companyId) {
        List<Car> cars = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(GET_CARS_BY_COMPANY)) {

            pstmt.setInt(1, companyId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                cars.add(new Car(rs.getInt("ID"), rs.getString("NAME"), rs.getInt("COMPANY_ID")));
            }
        } catch (SQLException e) {}
        return cars;
    }

    @Override
    public void createCar(String name, int companyId) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(CREATE_CAR)){

            pstmt.setString(1, name);
            pstmt.setInt(2, companyId);
            pstmt.executeUpdate();
            System.out.println("The car was created!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Car> getAvailableCarsByCompanyId(int companyId) {
        List<Car> cars = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(GET_AVAILABLE_CARS)){
            pstmt.setInt(1, companyId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                cars.add(new Car(rs.getInt("ID"), rs.getString("name"), rs.getInt("COMPANY_ID")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cars;
    }

    @Override
    public Optional<Car> getCarById(int carId) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(GET_CAR_BY_ID)){
            pstmt.setInt(1, carId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                return Optional.of(new Car(rs.getInt("ID"), rs.getString("NAME"), rs.getInt("COMPANY_ID")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    @Override
    public Optional<Company> getCompanyByCarId(int carId) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(GET_COMPANY_BY_CAR_ID)){
            pstmt.setInt(1, carId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                return Optional.of(new Company(rs.getInt("ID"), rs.getString("NAME")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }
}
