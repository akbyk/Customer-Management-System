package app;

import exception.InvalidBalanceException;
import model.Customer;
import service.CustomerService;
import util.DatabaseConnection;
import util.LoggerUtil;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

/**
 * Main application class for Customer Management System.
 * Provides a console-based interface for managing customers.
 * 
 * @author Customer Management System
 * @version 1.0
 */
public class MainApp {
    
    private static final Scanner scanner = new Scanner(System.in);
    private static final CustomerService customerService = new CustomerService();
    
    public static void main(String[] args) {
        System.out.println("Starting Customer Management System...");
        
        try {
            // Initialize database connection
            System.out.println("Initializing database connection...");
            if (!DatabaseConnection.testConnection()) {
                System.err.println("Failed to connect to database. Exiting...");
                System.exit(1);
            }
            
            System.out.println("Database connection successful!");
            LoggerUtil.logApplicationStart();
            System.out.println("Customer Management System started successfully!");
            
            // Main application loop
            boolean running = true;
            while (running) {
                try {
                    displayMenu();
                    int choice = getMenuChoice();
                    
                    switch (choice) {
                        case 1:
                            addCustomer();
                            break;
                        case 2:
                            viewAllCustomers();
                            break;
                        case 3:
                            searchCustomer();
                            break;
                        case 4:
                            updateCustomer();
                            break;
                        case 5:
                            deleteCustomer();
                            break;
                        case 6:
                            exportToCSV();
                            break;
                        case 7:
                            showReports();
                            break;
                        case 0:
                            running = false;
                            System.out.println("Thank you for using Customer Management System!");
                            break;
                        default:
                            System.out.println("Invalid choice. Please try again.");
                            break;
                    }
                    
                    if (running) {
                        System.out.println("\nPress Enter to continue...");
                        scanner.nextLine();
                    }
                } catch (Exception e) {
                    System.err.println("Error in main loop: " + e.getMessage());
                    e.printStackTrace();
                    System.out.println("Press Enter to continue...");
                    scanner.nextLine();
                }
            }
            
        } catch (Exception e) {
            System.err.println("Critical application error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                LoggerUtil.logApplicationShutdown();
                DatabaseConnection.closeConnection();
                scanner.close();
            } catch (Exception e) {
                System.err.println("Error during shutdown: " + e.getMessage());
            }
        }
    }
    
    /**
     * Displays the main menu.
     */
    private static void displayMenu() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("   Customer Management System");
        System.out.println("=".repeat(40));
        System.out.println("1. Add Customer");
        System.out.println("2. View All Customers");
        System.out.println("3. Search Customer");
        System.out.println("4. Update Customer");
        System.out.println("5. Delete Customer");
        System.out.println("6. Export to CSV");
        System.out.println("7. Reports");
        System.out.println("0. Exit");
        System.out.println("=".repeat(40));
        System.out.print("Enter your choice: ");
    }
    
    /**
     * Gets user's menu choice with validation.
     * 
     * @return the menu choice
     */
    private static int getMenuChoice() {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                int choice = Integer.parseInt(input);
                if (choice >= 0 && choice <= 7) {
                    return choice;
                } else {
                    System.out.print("Please enter a number between 0 and 7: ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
    
    /**
     * Handles adding a new customer.
     */
    private static void addCustomer() {
        System.out.println("\n--- Add New Customer ---");
        
        try {
            System.out.print("Enter customer name: ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Name cannot be empty!");
                return;
            }
            
            System.out.print("Enter email address: ");
            String email = scanner.nextLine().trim();
            if (email.isEmpty()) {
                System.out.println("Email cannot be empty!");
                return;
            }
            
            System.out.print("Enter phone number (optional): ");
            String phone = scanner.nextLine().trim();
            if (phone.isEmpty()) phone = null;
            
            System.out.print("Enter initial balance: $");
            double balance = Double.parseDouble(scanner.nextLine().trim());
            
            Customer customer = customerService.addCustomer(name, email, phone, balance);
            
            System.out.println("\n✅ Customer added successfully!");
            System.out.println("Customer Code: " + customer.getCustomerCode());
            System.out.println("VIP Status: " + (customer.isVip() ? "VIP" : "Regular"));
            
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid balance amount. Please enter a valid number.");
        } catch (InvalidBalanceException e) {
            System.out.println("❌ " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("❌ " + e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ Error adding customer: " + e.getMessage());
        }
    }
    
    /**
     * Displays all customers in a formatted table.
     */
    private static void viewAllCustomers() {
        System.out.println("\n--- All Customers ---");
        
        List<Customer> customers = customerService.getAllCustomers();
        
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }
        
        // Display header
        System.out.println(String.format("%-4s | %-12s | %-20s | %-25s | %-10s | %s",
                "ID", "Code", "Name", "Email", "Balance", "Status"));
        System.out.println("-".repeat(85));
        
        // Display customers
        for (Customer customer : customers) {
            System.out.println(customer.toDisplayString());
        }
        
        System.out.println("\nTotal customers: " + customers.size());
    }
    
    /**
     * Handles customer search functionality.
     */
    private static void searchCustomer() {
        System.out.println("\n--- Search Customers ---");
        System.out.print("Enter search term (name, email, or code): ");
        String searchTerm = scanner.nextLine().trim();
        
        if (searchTerm.isEmpty()) {
            System.out.println("Search term cannot be empty!");
            return;
        }
        
        List<Customer> customers = customerService.searchCustomers(searchTerm);
        
        if (customers.isEmpty()) {
            System.out.println("No customers found matching '" + searchTerm + "'");
            return;
        }
        
        System.out.println("\nSearch Results:");
        System.out.println(String.format("%-4s | %-12s | %-20s | %-25s | %-10s | %s",
                "ID", "Code", "Name", "Email", "Balance", "Status"));
        System.out.println("-".repeat(85));
        
        for (Customer customer : customers) {
            System.out.println(customer.toDisplayString());
        }
        
        System.out.println("\nFound " + customers.size() + " customer(s)");
    }
    
    /**
     * Handles customer update functionality.
     */
    private static void updateCustomer() {
        System.out.println("\n--- Update Customer ---");
        System.out.print("Enter customer ID to update: ");
        
        try {
            int customerId = Integer.parseInt(scanner.nextLine().trim());
            
            // Get current customer info
            List<Customer> allCustomers = customerService.getAllCustomers();
            Customer currentCustomer = allCustomers.stream()
                    .filter(c -> c.getId() == customerId)
                    .findFirst()
                    .orElse(null);
            
            if (currentCustomer == null) {
                System.out.println("❌ Customer with ID " + customerId + " not found!");
                return;
            }
            
            System.out.println("\nCurrent customer information:");
            System.out.println("Name: " + currentCustomer.getName());
            System.out.println("Email: " + currentCustomer.getEmail());
            System.out.println("Phone: " + (currentCustomer.getPhone() != null ? currentCustomer.getPhone() : "Not set"));
            System.out.println("Balance: $" + String.format("%.2f", currentCustomer.getBalance()));
            System.out.println("VIP Status: " + (currentCustomer.isVip() ? "VIP" : "Regular"));
            
            System.out.println("\nEnter new information (press Enter to keep current value):");
            
            System.out.print("New name: ");
            String newName = scanner.nextLine().trim();
            if (newName.isEmpty()) newName = null;
            
            System.out.print("New email: ");
            String newEmail = scanner.nextLine().trim();
            if (newEmail.isEmpty()) newEmail = null;
            
            System.out.print("New phone: ");
            String newPhone = scanner.nextLine().trim();
            if (newPhone.isEmpty()) newPhone = null;
            
            System.out.print("New balance: $");
            String balanceInput = scanner.nextLine().trim();
            Double newBalance = balanceInput.isEmpty() ? null : Double.parseDouble(balanceInput);
            
            Customer updatedCustomer = customerService.updateCustomer(customerId, newName, newEmail, newPhone, newBalance);
            
            System.out.println("\n✅ Customer updated successfully!");
            System.out.println("Updated customer information:");
            System.out.println("Name: " + updatedCustomer.getName());
            System.out.println("Email: " + updatedCustomer.getEmail());
            System.out.println("Phone: " + (updatedCustomer.getPhone() != null ? updatedCustomer.getPhone() : "Not set"));
            System.out.println("Balance: $" + String.format("%.2f", updatedCustomer.getBalance()));
            System.out.println("VIP Status: " + (updatedCustomer.isVip() ? "VIP" : "Regular"));
            
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid customer ID. Please enter a valid number.");
        } catch (InvalidBalanceException e) {
            System.out.println("❌ " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("❌ " + e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ Error updating customer: " + e.getMessage());
        }
    }
    
    /**
     * Handles customer deletion.
     */
    private static void deleteCustomer() {
        System.out.println("\n--- Delete Customer ---");
        System.out.println("1. Delete by ID");
        System.out.println("2. Delete by Customer Code");
        System.out.print("Choose option (1 or 2): ");
        
        String choice = scanner.nextLine().trim();
        
        try {
            if ("1".equals(choice)) {
                System.out.print("Enter customer ID to delete: ");
                int customerId = Integer.parseInt(scanner.nextLine().trim());
                
                System.out.print("Are you sure you want to delete this customer? (yes/no): ");
                String confirmation = scanner.nextLine().trim().toLowerCase();
                
                if ("yes".equals(confirmation) || "y".equals(confirmation)) {
                    if (customerService.deleteCustomer(customerId)) {
                        System.out.println("✅ Customer deleted successfully!");
                    } else {
                        System.out.println("❌ Failed to delete customer.");
                    }
                } else {
                    System.out.println("Deletion cancelled.");
                }
                
            } else if ("2".equals(choice)) {
                System.out.print("Enter customer code to delete: ");
                String customerCode = scanner.nextLine().trim();
                
                System.out.print("Are you sure you want to delete this customer? (yes/no): ");
                String confirmation = scanner.nextLine().trim().toLowerCase();
                
                if ("yes".equals(confirmation) || "y".equals(confirmation)) {
                    if (customerService.deleteCustomer(customerCode)) {
                        System.out.println("✅ Customer deleted successfully!");
                    } else {
                        System.out.println("❌ Failed to delete customer.");
                    }
                } else {
                    System.out.println("Deletion cancelled.");
                }
                
            } else {
                System.out.println("❌ Invalid choice. Please enter 1 or 2.");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid customer ID. Please enter a valid number.");
        } catch (IllegalArgumentException e) {
            System.out.println("❌ " + e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ Error deleting customer: " + e.getMessage());
        }
    }
    
    /**
     * Exports all customers to CSV file.
     */
    private static void exportToCSV() {
        System.out.println("\n--- Export to CSV ---");
        
        try {
            List<Customer> customers = customerService.getAllCustomers();
            
            if (customers.isEmpty()) {
                System.out.println("No customers to export.");
                return;
            }
            
            String filename = "customers.csv";
            try (FileWriter writer = new FileWriter(filename)) {
                // Write CSV header
                writer.append("ID,Customer Code,Name,Email,Phone,Balance,VIP Status\n");
                
                // Write customer data
                for (Customer customer : customers) {
                    writer.append(String.format("%d,%s,%s,%s,%s,%.2f,%s\n",
                            customer.getId(),
                            customer.getCustomerCode(),
                            customer.getName(),
                            customer.getEmail(),
                            customer.getPhone() != null ? customer.getPhone() : "",
                            customer.getBalance(),
                            customer.isVip() ? "VIP" : "Regular"
                    ));
                }
            }
            
            System.out.println("✅ Customers exported to " + filename + " successfully!");
            System.out.println("Total customers exported: " + customers.size());
            
        } catch (IOException e) {
            System.out.println("❌ Error exporting to CSV: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
    
    /**
     * Displays customer reports and statistics.
     */
    private static void showReports() {
        System.out.println("\n--- Customer Reports ---");
        
        try {
            CustomerService.CustomerStats stats = customerService.getCustomerStats();
            
            System.out.println("📊 Customer Statistics:");
            System.out.println("Total number of customers: " + stats.getTotalCustomers());
            System.out.println("Average balance: $" + String.format("%.2f", stats.getAverageBalance()));
            
            System.out.println("\n🏆 Top 5 VIP Customers by Balance:");
            List<Customer> topVipCustomers = stats.getTopVipCustomers();
            
            if (topVipCustomers.isEmpty()) {
                System.out.println("No VIP customers found.");
            } else {
                System.out.println(String.format("%-4s | %-12s | %-20s | %-10s",
                        "ID", "Code", "Name", "Balance"));
                System.out.println("-".repeat(50));
                
                for (Customer customer : topVipCustomers) {
                    System.out.println(String.format("%-4d | %-12s | %-20s | $%-10.2f",
                            customer.getId(),
                            customer.getCustomerCode(),
                            customer.getName(),
                            customer.getBalance()));
                }
            }
            
        } catch (Exception e) {
            System.out.println("❌ Error generating reports: " + e.getMessage());
        }
    }
}
