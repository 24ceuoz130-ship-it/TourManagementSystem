package com.tour.model;

import java.io.Serializable;

/**
 * User Model Class
 * Represents a user/customer in the Tour Management System
 * 
 * Database columns: id, username, password, full_name, role
 */
public class User implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private int id;
    private String username;      // Username for login
    private String password;      // User password
    private String fullName;      // Full name of user
    private String role;          // ADMIN or USER

    // ========== CONSTRUCTORS ==========
    
    /**
     * Default Constructor
     */
    public User() {
    }

    /**
     * Constructor for creating new user
     */
    public User(String username, String password, String fullName, String role) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.role = role;
    }

    /**
     * Constructor with all fields
     */
    public User(int id, String username, String password, String fullName, String role) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.role = role;
    }

    // ========== GETTERS & SETTERS ==========
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    // ========== UTILITY METHODS ==========
    
    /**
     * Check if user is admin
     */
    public boolean isAdmin() {
        return "ADMIN".equalsIgnoreCase(this.role);
    }

    /**
     * Check if user is regular user
     */
    public boolean isRegularUser() {
        return "USER".equalsIgnoreCase(this.role);
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", fullName='" + fullName + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}