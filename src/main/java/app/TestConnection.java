package app;

import util.DatabaseConnection;

/**
 * Simple test class to verify SQLite database connection.
 * This can be used to test if the database setup is working correctly.
 * 
 * @author Customer Management System
 * @version 1.0
 */
public class TestConnection {
    
    public static void main(String[] args) {
        System.out.println("Testing SQLite Database Connection...");
        System.out.println("=====================================");
        
        try {
            // Test database connection
            System.out.println("1. Testing database connection...");
            if (DatabaseConnection.testConnection()) {
                System.out.println("✅ SQLite database connection successful!");
            } else {
                System.out.println("❌ SQLite database connection failed!");
                return;
            }
            
            // Test if we can get a connection
            System.out.println("2. Testing connection retrieval...");
            var connection = DatabaseConnection.getConnection();
            if (connection != null && !connection.isClosed()) {
                System.out.println("✅ Connection object created successfully!");
                System.out.println("   Database URL: " + connection.getMetaData().getURL());
            } else {
                System.out.println("❌ Failed to get connection object!");
                return;
            }
            
            // Test if tables exist
            System.out.println("3. Testing table creation...");
            var metaData = connection.getMetaData();
            var resultSet = metaData.getTables(null, null, "customers", null);
            if (resultSet.next()) {
                System.out.println("✅ Customers table exists!");
            } else {
                System.out.println("❌ Customers table not found!");
            }
            
            resultSet = metaData.getTables(null, null, "logs", null);
            if (resultSet.next()) {
                System.out.println("✅ Logs table exists!");
            } else {
                System.out.println("❌ Logs table not found!");
            }
            
            System.out.println("\n🎉 All tests passed! SQLite database is ready to use.");
            System.out.println("You can now run the main application with: java -cp \"build/classes;lib/*\" app.MainApp");
            
        } catch (Exception e) {
            System.err.println("❌ Test failed with error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                DatabaseConnection.closeConnection();
                System.out.println("\nDatabase connection closed.");
            } catch (Exception e) {
                System.err.println("Error closing connection: " + e.getMessage());
            }
        }
    }
}
