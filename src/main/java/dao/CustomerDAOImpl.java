package dao;

import model.Customer;
import util.DatabaseConnection;
import util.LoggerUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of CustomerDAO interface.
 * Provides database operations for customer management using JDBC.
 * 
 * @author Customer Management System
 * @version 1.0
 */
public class CustomerDAOImpl implements CustomerDAO {
    
    @Override
    public boolean addCustomer(Customer customer) {
        String sql = "INSERT INTO customers (customer_code, name, email, phone, balance, vip) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, customer.getCustomerCode());
            pstmt.setString(2, customer.getName());
            pstmt.setString(3, customer.getEmail());
            pstmt.setString(4, customer.getPhone());
            pstmt.setDouble(5, customer.getBalance());
            pstmt.setBoolean(6, customer.isVip());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows > 0) {
                try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        customer.setId(generatedKeys.getInt(1));
                    }
                }
                LoggerUtil.logCustomerAction("ADD", customer.getCustomerCode(), "New customer added");
                return true;
            }
            
        } catch (SQLException e) {
            LoggerUtil.logError("Failed to add customer: " + customer.getCustomerCode(), e);
        }
        
        return false;
    }
    
    @Override
    public List<Customer> getAllCustomers() {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT * FROM customers ORDER BY id";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                customers.add(createCustomerFromResultSet(rs));
            }
            
            LoggerUtil.logInfo("Retrieved " + customers.size() + " customers from database");
            
        } catch (SQLException e) {
            LoggerUtil.logError("Failed to retrieve all customers", e);
        }
        
        return customers;
    }
    
    @Override
    public Customer getCustomerById(int id) {
        String sql = "SELECT * FROM customers WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return createCustomerFromResultSet(rs);
                }
            }
            
        } catch (SQLException e) {
            LoggerUtil.logError("Failed to retrieve customer by ID: " + id, e);
        }
        
        return null;
    }
    
    @Override
    public Customer getCustomerByCode(String customerCode) {
        String sql = "SELECT * FROM customers WHERE customer_code = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, customerCode);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return createCustomerFromResultSet(rs);
                }
            }
            
        } catch (SQLException e) {
            LoggerUtil.logError("Failed to retrieve customer by code: " + customerCode, e);
        }
        
        return null;
    }
    
    @Override
    public Customer getCustomerByEmail(String email) {
        String sql = "SELECT * FROM customers WHERE email = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, email);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return createCustomerFromResultSet(rs);
                }
            }
            
        } catch (SQLException e) {
            LoggerUtil.logError("Failed to retrieve customer by email: " + email, e);
        }
        
        return null;
    }
    
    @Override
    public List<Customer> searchCustomers(String searchTerm) {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT * FROM customers WHERE LOWER(name) LIKE ? OR LOWER(email) LIKE ? OR LOWER(customer_code) LIKE ? ORDER BY name";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            String searchPattern = "%" + searchTerm.toLowerCase() + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);
            pstmt.setString(3, searchPattern);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    customers.add(createCustomerFromResultSet(rs));
                }
            }
            
            LoggerUtil.logInfo("Search for '" + searchTerm + "' returned " + customers.size() + " results");
            
        } catch (SQLException e) {
            LoggerUtil.logError("Failed to search customers with term: " + searchTerm, e);
        }
        
        return customers;
    }
    
    @Override
    public boolean updateCustomer(Customer customer) {
        String sql = "UPDATE customers SET name = ?, email = ?, phone = ?, balance = ?, vip = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, customer.getName());
            pstmt.setString(2, customer.getEmail());
            pstmt.setString(3, customer.getPhone());
            pstmt.setDouble(4, customer.getBalance());
            pstmt.setBoolean(5, customer.isVip());
            pstmt.setInt(6, customer.getId());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows > 0) {
                LoggerUtil.logCustomerAction("UPDATE", customer.getCustomerCode(), "Customer information updated");
                return true;
            }
            
        } catch (SQLException e) {
            LoggerUtil.logError("Failed to update customer: " + customer.getCustomerCode(), e);
        }
        
        return false;
    }
    
    @Override
    public boolean deleteCustomerById(int id) {
        String sql = "DELETE FROM customers WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows > 0) {
                LoggerUtil.logCustomerAction("DELETE", "ID:" + id, "Customer deleted by ID");
                return true;
            }
            
        } catch (SQLException e) {
            LoggerUtil.logError("Failed to delete customer by ID: " + id, e);
        }
        
        return false;
    }
    
    @Override
    public boolean deleteCustomerByCode(String customerCode) {
        String sql = "DELETE FROM customers WHERE customer_code = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, customerCode);
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows > 0) {
                LoggerUtil.logCustomerAction("DELETE", customerCode, "Customer deleted by code");
                return true;
            }
            
        } catch (SQLException e) {
            LoggerUtil.logError("Failed to delete customer by code: " + customerCode, e);
        }
        
        return false;
    }
    
    @Override
    public boolean customerExistsByEmail(String email) {
        String sql = "SELECT COUNT(*) FROM customers WHERE email = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, email);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
            
        } catch (SQLException e) {
            LoggerUtil.logError("Failed to check customer existence by email: " + email, e);
        }
        
        return false;
    }
    
    @Override
    public boolean customerExistsByCode(String customerCode) {
        String sql = "SELECT COUNT(*) FROM customers WHERE customer_code = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, customerCode);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
            
        } catch (SQLException e) {
            LoggerUtil.logError("Failed to check customer existence by code: " + customerCode, e);
        }
        
        return false;
    }
    
    @Override
    public int getTotalCustomerCount() {
        String sql = "SELECT COUNT(*) FROM customers";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            if (rs.next()) {
                return rs.getInt(1);
            }
            
        } catch (SQLException e) {
            LoggerUtil.logError("Failed to get total customer count", e);
        }
        
        return 0;
    }
    
    @Override
    public double getAverageBalance() {
        String sql = "SELECT AVG(balance) FROM customers";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            if (rs.next()) {
                return rs.getDouble(1);
            }
            
        } catch (SQLException e) {
            LoggerUtil.logError("Failed to get average balance", e);
        }
        
        return 0.0;
    }
    
    @Override
    public List<Customer> getTopVipCustomers(int limit) {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT * FROM customers WHERE vip = 1 ORDER BY balance DESC LIMIT ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, limit);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    customers.add(createCustomerFromResultSet(rs));
                }
            }
            
            LoggerUtil.logInfo("Retrieved top " + customers.size() + " VIP customers");
            
        } catch (SQLException e) {
            LoggerUtil.logError("Failed to get top VIP customers", e);
        }
        
        return customers;
    }
    
    /**
     * Creates a Customer object from a ResultSet.
     * 
     * @param rs the ResultSet containing customer data
     * @return Customer object
     * @throws SQLException if database access error occurs
     */
    private Customer createCustomerFromResultSet(ResultSet rs) throws SQLException {
        Customer customer = new Customer();
        customer.setId(rs.getInt("id"));
        customer.setCustomerCode(rs.getString("customer_code"));
        customer.setName(rs.getString("name"));
        customer.setEmail(rs.getString("email"));
        customer.setPhone(rs.getString("phone"));
        customer.setBalance(rs.getDouble("balance"));
        customer.setVip(rs.getBoolean("vip"));
        
        // Handle timestamp if available
        Timestamp timestamp = rs.getTimestamp("created_at");
        if (timestamp != null) {
            customer.setCreatedAt(timestamp.toLocalDateTime());
        }
        
        return customer;
    }
}
