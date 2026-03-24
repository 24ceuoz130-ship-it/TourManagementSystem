package com.tour.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Database Utility Class
 * Handles PostgreSQL connection
 */
public class DBUtil {
    
    // PostgreSQL connection details
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/tour_db";
    private static final String DB_USER = "app_user";
    private static final String DB_PASSWORD = "app123";
    private static final String DB_DRIVER = "org.postgresql.Driver";

    // Static block to load PostgreSQL driver
    static {
        try {
            Class.forName(DB_DRIVER);
            System.out.println("✅ PostgreSQL Driver loaded successfully");
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Failed to load PostgreSQL Driver");
            e.printStackTrace();
        }
    }

    /**
     * Get database connection
     * @return Connection object
     * @throws SQLException if connection fails
     */
    public static Connection getConnection() throws SQLException {
        try {
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            System.out.println("✅ Database connected successfully");
            return conn;
        } catch (SQLException e) {
            System.err.println("❌ Failed to connect to database");
            System.err.println("URL: " + DB_URL);
            System.err.println("User: " + DB_USER);
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    /**
     * Close database connection
     * @param conn Connection object to close
     */
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
                System.out.println("✅ Connection closed successfully");
            } catch (SQLException e) {
                System.err.println("❌ Error closing connection: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
}