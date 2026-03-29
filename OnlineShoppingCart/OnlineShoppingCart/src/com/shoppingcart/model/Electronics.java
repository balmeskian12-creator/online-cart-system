package com.shoppingcart.model;

/**
 * Represents an Electronics product. Extends Product.
 * Demonstrates Inheritance and Polymorphism.
 *
 * @author OOP Final Project Group
 * @version 1.0
 */
public class Electronics extends Product {

    private String brand;
    private int warrantyMonths;

    /**
     * Constructor for Electronics.
     *
     * @param productId      unique identifier
     * @param name           product name
     * @param price          price
     * @param stockQuantity  available stock
     * @param description    description
     * @param brand          brand name
     * @param warrantyMonths warranty duration in months
     */
    public Electronics(String productId, String name, double price, int stockQuantity,
                       String description, String brand, int warrantyMonths) {
        super(productId, name, price, stockQuantity, description);
        setBrand(brand);
        setWarrantyMonths(warrantyMonths);
    }

    // Getters
    public String getBrand() { return brand; }
    public int getWarrantyMonths() { return warrantyMonths; }

    // Setters with validation
    public void setBrand(String brand) {
        if (brand == null || brand.trim().isEmpty()) {
            throw new IllegalArgumentException("Brand cannot be empty.");
        }
        this.brand = brand.trim();
    }

    public void setWarrantyMonths(int warrantyMonths) {
        if (warrantyMonths < 0) {
            throw new IllegalArgumentException("Warranty months cannot be negative.");
        }
        this.warrantyMonths = warrantyMonths;
    }

    /**
     * Returns category label — Polymorphism.
     */
    @Override
    public String getCategory() {
        return "Electronics";
    }

    /**
     * Returns formatted details including brand and warranty — Polymorphism.
     */
    @Override
    public String getDetails() {
        return String.format(
            "%-12s | %-25s | Brand: %-12s | Warranty: %d mo | $%.2f | Stock: %d",
            getCategory(), getName(), brand, warrantyMonths, getPrice(), getStockQuantity()
        );
    }
}
