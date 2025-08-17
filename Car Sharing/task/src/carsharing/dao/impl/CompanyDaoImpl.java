package carsharing.dao.impl;

import carsharing.dao.CompanyDao;
import carsharing.model.Company;
import carsharing.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CompanyDaoImpl implements CompanyDao {
    private static final String GET_ALL_COMPANIES = "SELECT ID, NAME FROM COMPANY ORDER BY ID";
    private static final String CREATE_COMPANY = "INSERT INTO COMPANY (NAME) VALUES (?)";

    @Override
    public List<Company> getAllCompanies() {
        List<Company> companies = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(GET_ALL_COMPANIES);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                companies.add(new Company(rs.getInt("ID"), rs.getString("NAME")));
            }
        } catch (SQLException e) {}
        return companies;
    }

    @Override
    public void createCompany(String name) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(CREATE_COMPANY)) {

            pstmt.setString(1, name);
            pstmt.executeUpdate();
            System.out.println("The company was created!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

