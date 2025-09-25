package util;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Utility class for logging operations.
 * Logs to both database (logs table) and file (app.log).
 * 
 * @author Customer Management System
 * @version 1.0
 */
public class LoggerUtil {
    
    private static final String LOG_FILE = "app.log";
    private static final DateTimeFormatter TIMESTAMP_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    /**
     * Logs an info message to both database and file.
     * 
     * @param message the message to log
     */
    public static void logInfo(String message) {
        log("INFO", message, null);
    }
    
    /**
     * Logs an error message to both database and file.
     * 
     * @param message the error message
     * @param throwable the exception that caused the error
     */
    public static void logError(String message, Throwable throwable) {
        String details = throwable != null ? throwable.getMessage() : null;
        log("ERROR", message, details);
    }
    
    /**
     * Logs a warning message to both database and file.
     * 
     * @param message the warning message
     */
    public static void logWarning(String message) {
        log("WARNING", message, null);
    }
    
    /**
     * Logs a customer action to both database and file.
     * 
     * @param action the action performed (ADD, UPDATE, DELETE, etc.)
     * @param customerCode the customer code involved
     * @param details additional details about the action
     */
    public static void logCustomerAction(String action, String customerCode, String details) {
        String message = String.format("Customer %s: %s", customerCode, action);
        if (details != null && !details.isEmpty()) {
            message += " - " + details;
        }
        log(action, message, details);
    }
    
    /**
     * Core logging method that writes to both database and file.
     * 
     * @param level the log level (INFO, ERROR, WARNING, etc.)
     * @param message the message to log
     * @param details additional details
     */
    private static void log(String level, String message, String details) {
        String timestamp = LocalDateTime.now().format(TIMESTAMP_FORMATTER);
        String logEntry = String.format("[%s] %s: %s", timestamp, level, message);
        
        // Log to file
        logToFile(logEntry);
        
        // Log to database
        logToDatabase(level, message, details);
    }
    
    /**
     * Writes log entry to file.
     * 
     * @param logEntry the formatted log entry
     */
    private static void logToFile(String logEntry) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(LOG_FILE, true))) {
            writer.println(logEntry);
        } catch (IOException e) {
            System.err.println("Failed to write to log file: " + e.getMessage());
        }
    }
    
    /**
     * Writes log entry to database.
     * 
     * @param action the action/level
     * @param message the message
     * @param details additional details
     */
    private static void logToDatabase(String action, String message, String details) {
        try {
            // Check if database connection is available to avoid circular dependency
            if (!DatabaseConnection.isConnectionValid()) {
                return; // Skip database logging if connection is not available
            }
            
            try (Connection conn = DatabaseConnection.getConnection()) {
                String sql = "INSERT INTO logs (action, details) VALUES (?, ?)";
                try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                    pstmt.setString(1, action);
                    pstmt.setString(2, details != null ? details : message);
                    pstmt.executeUpdate();
                }
            }
        } catch (SQLException e) {
            // Silently fail to avoid circular dependency issues
            // System.err.println("Failed to write to database log: " + e.getMessage());
        }
    }
    
    /**
     * Logs application startup.
     */
    public static void logApplicationStart() {
        logInfo("Customer Management System started");
    }
    
    /**
     * Logs application shutdown.
     */
    public static void logApplicationShutdown() {
        logInfo("Customer Management System shutting down");
    }
    
    /**
     * Logs database operations.
     * 
     * @param operation the database operation
     * @param table the table name
     * @param recordId the record ID (if applicable)
     */
    public static void logDatabaseOperation(String operation, String table, String recordId) {
        String message = String.format("Database %s on %s", operation, table);
        if (recordId != null) {
            message += " (ID: " + recordId + ")";
        }
        logInfo(message);
    }
    
    /**
     * Logs user actions.
     * 
     * @param action the user action
     * @param details additional details
     */
    public static void logUserAction(String action, String details) {
        logInfo("User action: " + action + (details != null ? " - " + details : ""));
    }
}
