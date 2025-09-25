package model;

import java.time.LocalDateTime;

/**
 * Customer model class representing a customer entity.
 * Contains all customer information including personal details and account balance.
 * 
 * @author Customer Management System
 * @version 1.0
 */
public class Customer {
    private int id;
    private String customerCode;
    private String name;
    private String email;
    private String phone;
    private double balance;
    private boolean vip;
    private LocalDateTime createdAt;

    // Default constructor
    public Customer() {
        this.vip = false;
        this.balance = 0.0;
    }

    // Constructor with all fields
    public Customer(String customerCode, String name, String email, String phone, double balance) {
        this.customerCode = customerCode;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.balance = balance;
        this.vip = balance > 50000; // Auto-set VIP status based on balance
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCustomerCode() {
        return customerCode;
    }

    public void setCustomerCode(String customerCode) {
        this.customerCode = customerCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
        // Auto-update VIP status when balance changes
        this.vip = balance > 50000;
    }

    public boolean isVip() {
        return vip;
    }

    public void setVip(boolean vip) {
        this.vip = vip;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    /**
     * Updates VIP status based on current balance
     */
    public void updateVipStatus() {
        this.vip = this.balance > 50000;
    }

    @Override
    public String toString() {
        return String.format("Customer{id=%d, code='%s', name='%s', email='%s', phone='%s', balance=%.2f, vip=%s}",
                id, customerCode, name, email, phone, balance, vip);
    }

    /**
     * Returns a formatted string for display in customer lists
     */
    public String toDisplayString() {
        return String.format("%-4d | %-12s | %-20s | %-25s | $%-10.2f | %s",
                id, customerCode, name, email, balance, vip ? "VIP" : "Regular");
    }
}
