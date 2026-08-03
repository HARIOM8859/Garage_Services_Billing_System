package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class dbconfig {

    private static final String URL = "jdbc:mysql://localhost:3306/grage";
    private static final String User = "root";
    private static final String Password = "password";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL JDBC Driver not found!", e);
        }

        return DriverManager.getConnection(URL, User, Password);
    }
}