package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Database connection utility class for managing SQLite database connections.
 * Uses SQLite file-based database with automatic table creation.
 * 
 * @author Customer Management System
 * @version 1.0
 */
public class DatabaseConnection {
    
    private static final String SQLITE_DB_URL = "jdbc:sqlite:customers.db";
    
    private static Connection connection = null;
    
    /**
     * Gets a database connection. Creates a new connection if none exists.
     * 
     * @return Connection object
     * @throws SQLException if database connection fails
     */
    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                connection = DriverManager.getConnection(SQLITE_DB_URL);
                
                // Initialize database tables
                initializeDatabase();
                
                // Log to file only to avoid circular dependency
                System.out.println("SQLite database connection established successfully");
            } catch (SQLException e) {
                LoggerUtil.logError("Failed to establish SQLite database connection", e);
                throw e;
            }
        }
        return connection;
    }
    
    /**
     * Closes the database connection.
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                // Log to file only to avoid circular dependency
                System.out.println("Database connection closed");
            }
        } catch (SQLException e) {
            LoggerUtil.logError("Error closing database connection", e);
        }
    }
    
    /**
     * Initializes the database by creating required tables if they don't exist.
     */
    private static void initializeDatabase() {
        try (Statement stmt = getConnection().createStatement()) {
            
            // Create customers table for SQLite
            String createCustomersTable = "CREATE TABLE IF NOT EXISTS customers (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "customer_code TEXT UNIQUE NOT NULL," +
                "name TEXT NOT NULL," +
                "email TEXT UNIQUE NOT NULL," +
                "phone TEXT," +
                "balance REAL DEFAULT 0," +
                "vip BOOLEAN DEFAULT 0," +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                ")";
            
            stmt.execute(createCustomersTable);
            
            // Create logs table for SQLite
            String createLogsTable = "CREATE TABLE IF NOT EXISTS logs (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "action TEXT NOT NULL," +
                "details TEXT," +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                ")";
            
            stmt.execute(createLogsTable);
            
            // Log to file only to avoid circular dependency
            System.out.println("SQLite database tables initialized successfully");
            
        } catch (SQLException e) {
            LoggerUtil.logError("Failed to initialize SQLite database tables", e);
            throw new RuntimeException("SQLite database initialization failed", e);
        }
    }
    
    /**
     * This method is no longer needed as the application uses SQLite only.
     * Kept for backward compatibility.
     */
    @Deprecated
    public static void setUseMySQL(boolean useMySQL) {
        // SQLite is always used now
        System.out.println("MySQL configuration ignored - using SQLite only");
    }
    
    /**
     * Checks if the database connection is valid.
     * 
     * @return true if connection is valid, false otherwise
     */
    public static boolean isConnectionValid() {
        try {
            return connection != null && !connection.isClosed() && connection.isValid(5);
        } catch (SQLException e) {
            return false;
        }
    }
    
    /**
     * Tests the database connection.
     * 
     * @return true if connection test is successful
     */
    public static boolean testConnection() {
        try {
            Connection conn = getConnection();
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            LoggerUtil.logError("Database connection test failed", e);
            return false;
        }
    }
}
