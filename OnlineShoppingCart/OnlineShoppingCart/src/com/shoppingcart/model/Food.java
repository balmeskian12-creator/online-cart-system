package com.shoppingcart.model;

/**
 * Represents a Food product. Extends Product.
 * Demonstrates Inheritance and Polymorphism.
 *
 * @author OOP Final Project Group
 * @version 1.0
 */
public class Food extends Product {

    private String expiryDate;
    private boolean isOrganic;
    private double weightKg;

    /**
     * Constructor for Food.
     *
     * @param productId     unique identifier
     * @param name          product name
     * @param price         price
     * @param stockQuantity available stock
     * @param description   description
     * @param expiryDate    expiry date string (e.g., "2025-12-31")
     * @param isOrganic     whether the product is organic
     * @param weightKg      weight in kilograms
     */
    public Food(String productId, String name, double price, int stockQuantity,
                String description, String expiryDate, boolean isOrganic, double weightKg) {
        super(productId, name, price, stockQuantity, description);
        setExpiryDate(expiryDate);
        this.isOrganic = isOrganic;
        setWeightKg(weightKg);
    }

    // Getters
    public String getExpiryDate() { return expiryDate; }
    public boolean isOrganic() { return isOrganic; }
    public double getWeightKg() { return weightKg; }

    // Setters with validation
    public void setExpiryDate(String expiryDate) {
        if (expiryDate == null || expiryDate.trim().isEmpty()) {
            throw new IllegalArgumentException("Expiry date cannot be empty.");
        }
        this.expiryDate = expiryDate.trim();
    }

    public void setOrganic(boolean organic) {
        this.isOrganic = organic;
    }

    public void setWeightKg(double weightKg) {
        if (weightKg <= 0) {
            throw new IllegalArgumentException("Weight must be positive.");
        }
        this.weightKg = weightKg;
    }

    /**
     * Returns category label — Polymorphism.
     */
    @Override
    public String getCategory() {
        return "Food";
    }

    /**
     * Returns formatted details including expiry and organic flag — Polymorphism.
     */
    @Override
    public String getDetails() {
        return String.format(
            "%-12s | %-25s | Expiry: %-12s | Organic: %-3s | %.2f kg | $%.2f | Stock: %d",
            getCategory(), getName(), expiryDate, (isOrganic ? "Yes" : "No"), weightKg, getPrice(), getStockQuantity()
        );
    }
}
