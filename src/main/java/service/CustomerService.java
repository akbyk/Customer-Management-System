package service;

import dao.CustomerDAO;
import dao.CustomerDAOImpl;
import exception.InvalidBalanceException;
import model.Customer;
import util.LoggerUtil;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Service layer for customer business logic.
 * Implements business rules and validation before calling DAO layer.
 * 
 * @author Customer Management System
 * @version 1.0
 */
public class CustomerService {
    
    private final CustomerDAO customerDAO;
    private int customerCounter = 1;
    
    public CustomerService() {
        this.customerDAO = new CustomerDAOImpl();
    }
    
    /**
     * Adds a new customer with business rule validation.
     * 
     * @param name customer name
     * @param email customer email
     * @param phone customer phone
     * @param balance initial balance
     * @return the created customer
     * @throws InvalidBalanceException if balance is negative
     * @throws IllegalArgumentException if email already exists
     */
    public Customer addCustomer(String name, String email, String phone, double balance) 
            throws InvalidBalanceException, IllegalArgumentException {
        
        // Validate balance
        if (balance < 0) {
            throw InvalidBalanceException.negativeBalance(balance);
        }
        
        // Check for duplicate email
        if (customerDAO.customerExistsByEmail(email)) {
            throw new IllegalArgumentException("Customer with email '" + email + "' already exists");
        }
        
        // Generate customer code
        String customerCode = generateCustomerCode();
        
        // Create customer object
        Customer customer = new Customer(customerCode, name, email, phone, balance);
        
        // Add to database
        if (customerDAO.addCustomer(customer)) {
            LoggerUtil.logCustomerAction("ADD", customerCode, 
                String.format("Name: %s, Email: %s, Balance: $%.2f", name, email, balance));
            return customer;
        } else {
            throw new RuntimeException("Failed to add customer to database");
        }
    }
    
    /**
     * Retrieves all customers.
     * 
     * @return list of all customers
     */
    public List<Customer> getAllCustomers() {
        return customerDAO.getAllCustomers();
    }
    
    /**
     * Searches for customers by name, email, or customer code.
     * 
     * @param searchTerm the search term
     * @return list of matching customers
     */
    public List<Customer> searchCustomers(String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return getAllCustomers();
        }
        return customerDAO.searchCustomers(searchTerm.trim());
    }
    
    /**
     * Updates customer information with business rule validation.
     * 
     * @param customerId the customer ID
     * @param name new name (can be null to keep existing)
     * @param email new email (can be null to keep existing)
     * @param phone new phone (can be null to keep existing)
     * @param balance new balance (can be null to keep existing)
     * @return the updated customer
     * @throws InvalidBalanceException if balance is negative
     * @throws IllegalArgumentException if customer not found or email already exists
     */
    public Customer updateCustomer(int customerId, String name, String email, String phone, Double balance)
            throws InvalidBalanceException, IllegalArgumentException {
        
        Customer customer = customerDAO.getCustomerById(customerId);
        if (customer == null) {
            throw new IllegalArgumentException("Customer with ID " + customerId + " not found");
        }
        
        // Update fields if provided
        if (name != null && !name.trim().isEmpty()) {
            customer.setName(name.trim());
        }
        
        if (email != null && !email.trim().isEmpty()) {
            // Check if email is different and not already taken
            if (!email.equals(customer.getEmail()) && customerDAO.customerExistsByEmail(email)) {
                throw new IllegalArgumentException("Email '" + email + "' is already taken by another customer");
            }
            customer.setEmail(email.trim());
        }
        
        if (phone != null) {
            customer.setPhone(phone.trim().isEmpty() ? null : phone.trim());
        }
        
        if (balance != null) {
            if (balance < 0) {
                throw InvalidBalanceException.negativeBalance(balance);
            }
            customer.setBalance(balance);
        }
        
        // Update VIP status based on current balance
        customer.updateVipStatus();
        
        // Save to database
        if (customerDAO.updateCustomer(customer)) {
            LoggerUtil.logCustomerAction("UPDATE", customer.getCustomerCode(),
                String.format("Updated: Name=%s, Email=%s, Phone=%s, Balance=$%.2f, VIP=%s",
                    customer.getName(), customer.getEmail(), customer.getPhone(), 
                    customer.getBalance(), customer.isVip()));
            return customer;
        } else {
            throw new RuntimeException("Failed to update customer in database");
        }
    }
    
    /**
     * Deletes a customer by ID.
     * 
     * @param customerId the customer ID
     * @return true if deleted successfully
     * @throws IllegalArgumentException if customer not found
     */
    public boolean deleteCustomer(int customerId) throws IllegalArgumentException {
        Customer customer = customerDAO.getCustomerById(customerId);
        if (customer == null) {
            throw new IllegalArgumentException("Customer with ID " + customerId + " not found");
        }
        
        String customerCode = customer.getCustomerCode();
        if (customerDAO.deleteCustomerById(customerId)) {
            LoggerUtil.logCustomerAction("DELETE", customerCode, "Customer deleted");
            return true;
        } else {
            throw new RuntimeException("Failed to delete customer from database");
        }
    }
    
    /**
     * Deletes a customer by customer code.
     * 
     * @param customerCode the customer code
     * @return true if deleted successfully
     * @throws IllegalArgumentException if customer not found
     */
    public boolean deleteCustomer(String customerCode) throws IllegalArgumentException {
        Customer customer = customerDAO.getCustomerByCode(customerCode);
        if (customer == null) {
            throw new IllegalArgumentException("Customer with code '" + customerCode + "' not found");
        }
        
        if (customerDAO.deleteCustomerByCode(customerCode)) {
            LoggerUtil.logCustomerAction("DELETE", customerCode, "Customer deleted");
            return true;
        } else {
            throw new RuntimeException("Failed to delete customer from database");
        }
    }
    
    /**
     * Gets customer statistics.
     * 
     * @return CustomerStats object with statistics
     */
    public CustomerStats getCustomerStats() {
        int totalCustomers = customerDAO.getTotalCustomerCount();
        double averageBalance = customerDAO.getAverageBalance();
        List<Customer> topVipCustomers = customerDAO.getTopVipCustomers(5);
        
        return new CustomerStats(totalCustomers, averageBalance, topVipCustomers);
    }
    
    /**
     * Generates a unique customer code in format CUS-YYYY-NNNN.
     * 
     * @return unique customer code
     */
    private String generateCustomerCode() {
        String year = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy"));
        String sequence = String.format("%04d", customerCounter++);
        return "CUS-" + year + "-" + sequence;
    }
    
    /**
     * Inner class to hold customer statistics.
     */
    public static class CustomerStats {
        private final int totalCustomers;
        private final double averageBalance;
        private final List<Customer> topVipCustomers;
        
        public CustomerStats(int totalCustomers, double averageBalance, List<Customer> topVipCustomers) {
            this.totalCustomers = totalCustomers;
            this.averageBalance = averageBalance;
            this.topVipCustomers = topVipCustomers;
        }
        
        public int getTotalCustomers() {
            return totalCustomers;
        }
        
        public double getAverageBalance() {
            return averageBalance;
        }
        
        public List<Customer> getTopVipCustomers() {
            return topVipCustomers;
        }
    }
}
