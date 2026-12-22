package com.insurance.util;

import java.sql.Connection;
import java.sql.DriverManager;
public class DBConnection {
    private static final String URL ="jdbc:mysql://localhost:3306/insurance_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = System.getenv("DB_PASSWORD");
    public static Connection getConnection() {
        Connection connection = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                URL, USERNAME, PASSWORD
            );
            System.out.println("Database connected successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return connection;
    }
}
