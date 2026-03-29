package com.shoppingcart.model;

/**
 * Represents a registered user account in the shopping system.
 * Demonstrates Encapsulation with private fields and validated setters.
 *
 * @author OOP Final Project Group
 * @version 1.0
 */
public class User {

    private String userId;
    private String name;
    private String email;
    private String passwordHash;
    private String address;

    /**
     * Constructor for User.
     *
     * @param userId       unique user identifier
     * @param name         full name
     * @param email        email address
     * @param passwordHash hashed password (not stored in plain text)
     * @param address      delivery address
     */
    public User(String userId, String name, String email, String passwordHash, String address) {
        setUserId(userId);
        setName(name);
        setEmail(email);
        this.passwordHash = passwordHash;
        setAddress(address);
    }

    // Getters
    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPasswordHash() { return passwordHash; }
    public String getAddress() { return address; }

    // Setters with validation
    public void setUserId(String userId) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("User ID cannot be empty.");
        }
        this.userId = userId.trim();
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email address.");
        }
        this.email = email.trim().toLowerCase();
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public void setAddress(String address) {
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Address cannot be empty.");
        }
        this.address = address.trim();
    }

    /**
     * Simple password verification — compares hashed values.
     *
     * @param inputHash hashed input to compare
     * @return true if matches stored hash
     */
    public boolean verifyPassword(String inputHash) {
        return this.passwordHash.equals(inputHash);
    }

    @Override
    public String toString() {
        return String.format("User[%s] %s <%s>", userId, name, email);
    }
}
