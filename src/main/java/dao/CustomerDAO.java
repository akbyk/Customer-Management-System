package dao;

import model.Customer;
import java.util.List;

/**
 * Data Access Object interface for Customer operations.
 * Defines the contract for customer data access operations.
 * 
 * @author Customer Management System
 * @version 1.0
 */
public interface CustomerDAO {
    
    /**
     * Adds a new customer to the database.
     * 
     * @param customer the customer to add
     * @return true if customer was added successfully, false otherwise
     */
    boolean addCustomer(Customer customer);
    
    /**
     * Retrieves all customers from the database.
     * 
     * @return list of all customers
     */
    List<Customer> getAllCustomers();
    
    /**
     * Retrieves a customer by their ID.
     * 
     * @param id the customer ID
     * @return the customer if found, null otherwise
     */
    Customer getCustomerById(int id);
    
    /**
     * Retrieves a customer by their customer code.
     * 
     * @param customerCode the customer code
     * @return the customer if found, null otherwise
     */
    Customer getCustomerByCode(String customerCode);
    
    /**
     * Retrieves a customer by their email address.
     * 
     * @param email the email address
     * @return the customer if found, null otherwise
     */
    Customer getCustomerByEmail(String email);
    
    /**
     * Searches for customers by name, email, or customer code.
     * 
     * @param searchTerm the search term
     * @return list of matching customers
     */
    List<Customer> searchCustomers(String searchTerm);
    
    /**
     * Updates an existing customer.
     * 
     * @param customer the customer with updated information
     * @return true if customer was updated successfully, false otherwise
     */
    boolean updateCustomer(Customer customer);
    
    /**
     * Deletes a customer by their ID.
     * 
     * @param id the customer ID
     * @return true if customer was deleted successfully, false otherwise
     */
    boolean deleteCustomerById(int id);
    
    /**
     * Deletes a customer by their customer code.
     * 
     * @param customerCode the customer code
     * @return true if customer was deleted successfully, false otherwise
     */
    boolean deleteCustomerByCode(String customerCode);
    
    /**
     * Checks if a customer exists with the given email.
     * 
     * @param email the email to check
     * @return true if customer exists, false otherwise
     */
    boolean customerExistsByEmail(String email);
    
    /**
     * Checks if a customer exists with the given customer code.
     * 
     * @param customerCode the customer code to check
     * @return true if customer exists, false otherwise
     */
    boolean customerExistsByCode(String customerCode);
    
    /**
     * Gets the total number of customers in the database.
     * 
     * @return the total number of customers
     */
    int getTotalCustomerCount();
    
    /**
     * Gets the average balance of all customers.
     * 
     * @return the average balance
     */
    double getAverageBalance();
    
    /**
     * Gets the top VIP customers by balance.
     * 
     * @param limit the maximum number of customers to return
     * @return list of top VIP customers
     */
    List<Customer> getTopVipCustomers(int limit);
}
