package com.demo;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.SQLWarning;

public class DBConnection {
    private static final String URL =
            "jdbc:mysql://localhost:3306/authdb?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "Darshana1211";
    public static Connection getConnection() {
        Connection con = null;
        try {
            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Establish Connection
            con = DriverManager.getConnection(URL, USER, PASSWORD);
            // Check SQL Warnings
            SQLWarning warning = con.getWarnings();
            if (warning != null) {
                System.out.println("SQL Warning: " + warning.getMessage());
            }
        } catch (ClassNotFoundException e) {
            System.out.println("Driver not found");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
            e.printStackTrace();
        }
        return con;
    }
}