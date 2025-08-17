package carsharing.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {

    private static final String JDBC_DRIVER = "org.h2.Driver";
    private static final String DB_URL_BASE = "jdbc:h2:./src/carsharing/db/";
    private static String DB_URL = "";

    public static void initialize(String dbFileName) {
        DB_URL = DB_URL_BASE + dbFileName + ";DB_CLOSE_DELAY=0";
        try {
            Class.forName(JDBC_DRIVER);
            try (Connection conn = getConnection();
                 Statement stmt = conn.createStatement()) {

                String sqlCompany = "CREATE TABLE IF NOT EXISTS COMPANY (" +
                        "ID INT PRIMARY KEY AUTO_INCREMENT, " +
                        "NAME VARCHAR(255) UNIQUE NOT NULL)";
                stmt.executeUpdate(sqlCompany);

                String sqlCar = "CREATE TABLE IF NOT EXISTS CAR (" +
                        "ID INT PRIMARY KEY AUTO_INCREMENT, " +
                        "NAME VARCHAR(255) UNIQUE NOT NULL, " +
                        "COMPANY_ID INT NOT NULL, " +
                        "CONSTRAINT FK_CAR_COMPANY FOREIGN KEY (COMPANY_ID) " +
                        "REFERENCES COMPANY(ID))";
                stmt.executeUpdate(sqlCar);

                String sqlCustomer = "CREATE TABLE IF NOT EXISTS CUSTOMER (" +
                        "ID INT PRIMARY KEY AUTO_INCREMENT, " +
                        "NAME VARCHAR(255) UNIQUE NOT NULL, " +
                        "RENTED_CAR_ID INT, " +
                        "CONSTRAINT FK_CUSTOMER_CAR FOREIGN KEY (RENTED_CAR_ID) " +
                        "REFERENCES CAR(ID))";
                stmt.executeUpdate(sqlCustomer);
            }
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Cannot initialize database!", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        if (DB_URL.isEmpty()) {
            throw new IllegalStateException("Database has not been initialized. Call DBConnection.initialize() first.");
        }
        Connection conn = DriverManager.getConnection(DB_URL);
        conn.setAutoCommit(true);
        return conn;
    }
}