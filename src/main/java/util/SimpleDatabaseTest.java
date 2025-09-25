package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Simple database test without logging to avoid circular dependencies.
 * 
 * @author Customer Management System
 * @version 1.0
 */
public class SimpleDatabaseTest {
    
    private static final String SQLITE_DB_URL = "jdbc:sqlite:test_customers.db";
    
    public static void main(String[] args) {
        System.out.println("Testing SQLite Database Connection...");
        System.out.println("=====================================");
        
        Connection conn = null;
        try {
            // Test basic connection
            System.out.println("1. Testing basic SQLite connection...");
            conn = DriverManager.getConnection(SQLITE_DB_URL);
            System.out.println("✅ SQLite connection successful!");
            
            // Test table creation
            System.out.println("2. Testing table creation...");
            try (Statement stmt = conn.createStatement()) {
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
                System.out.println("✅ Customers table created successfully!");
                
                String createLogsTable = "CREATE TABLE IF NOT EXISTS logs (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "action TEXT NOT NULL," +
                    "details TEXT," +
                    "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                    ")";
                
                stmt.execute(createLogsTable);
                System.out.println("✅ Logs table created successfully!");
            }
            
            // Test insert
            System.out.println("3. Testing data insertion...");
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("INSERT INTO customers (customer_code, name, email, balance, vip) VALUES ('TEST-001', 'Test Customer', 'test@example.com', 1000.0, 0)");
                System.out.println("✅ Test data inserted successfully!");
            }
            
            System.out.println("\n🎉 All SQLite tests passed!");
            System.out.println("Database file created: test_customers.db");
            System.out.println("You can now run the main application.");
            
        } catch (SQLException e) {
            System.err.println("❌ SQLite test failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (conn != null && !conn.isClosed()) {
                    conn.close();
                    System.out.println("Database connection closed.");
                }
            } catch (SQLException e) {
                System.err.println("Error closing connection: " + e.getMessage());
            }
        }
    }
}
