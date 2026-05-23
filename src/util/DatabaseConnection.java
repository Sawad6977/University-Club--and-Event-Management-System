package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DatabaseConnection {

    // Database configuration constants (Final fields)
    private static final String DB_URL      = "jdbc:mysql://localhost:3306/university_events";
    private static final String DB_USER     = "root";
    private static final String DB_PASSWORD = ""; // Change this
    private static final String DB_DRIVER   = "com.mysql.cj.jdbc.Driver";

    // Singleton connection instance
    private static Connection connection = null;

    // Private constructor - no instantiation
    private DatabaseConnection() {}

    /**
     * Get database connection (Singleton pattern)
     * JDBC Step 1 + Step 2
     */
    public static Connection getConnection() throws SQLException {
        try {
            if (connection == null || connection.isClosed()) {
                // JDBC Step 1: Load the MySQL JDBC Driver
                Class.forName(DB_DRIVER);

                // JDBC Step 2: Establish the connection
                connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                System.out.println("[DB] Connected to database successfully!");
            }
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found. Add mysql-connector-j.jar to classpath.\n" + e.getMessage());
        }
        return connection;
    }

    /**
     * Close the connection
     * JDBC Step 6: Always close resources
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                connection = null;
                System.out.println("[DB] Connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("[DB] Error closing connection: " + e.getMessage());
        }
    }

    /**
     * Test the database connection
     */
    public static boolean testConnection() {
        try {
            Connection conn = getConnection();
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("[DB] Connection test failed: " + e.getMessage());
            return false;
        }
    }
}
