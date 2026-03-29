package com.shoppingcart.model;

/**
 * Abstract base class representing a product in the online shopping system.
 * Demonstrates Abstraction and Encapsulation OOP pillars.
 *
 * @author OOP Final Project Group
 * @version 1.0
 */
public abstract class Product {

    // Private fields — Encapsulation
    private String productId;
    private String name;
    private double price;
    private int stockQuantity;
    private String description;

    /**
     * Constructor for Product.
     *
     * @param productId      unique product identifier
     * @param name           product name
     * @param price          product price (must be >= 0)
     * @param stockQuantity  available stock (must be >= 0)
     * @param description    product description
     */
    public Product(String productId, String name, double price, int stockQuantity, String description) {
        setProductId(productId);
        setName(name);
        setPrice(price);
        setStockQuantity(stockQuantity);
        this.description = description;
    }

    // Getters
    public String getProductId() { return productId; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStockQuantity() { return stockQuantity; }
    public String getDescription() { return description; }

    // Setters with validation
    public void setProductId(String productId) {
        if (productId == null || productId.trim().isEmpty()) {
            throw new IllegalArgumentException("Product ID cannot be empty.");
        }
        this.productId = productId.trim();
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be empty.");
        }
        this.name = name.trim();
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        this.price = price;
    }

    public void setStockQuantity(int stockQuantity) {
        if (stockQuantity < 0) {
            throw new IllegalArgumentException("Stock quantity cannot be negative.");
        }
        this.stockQuantity = stockQuantity;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Reduces stock by given amount when an item is purchased.
     *
     * @param quantity amount to reduce
     * @throws IllegalArgumentException if quantity exceeds available stock
     */
    public void reduceStock(int quantity) {
        if (quantity > stockQuantity) {
            throw new IllegalArgumentException("Insufficient stock for product: " + name);
        }
        this.stockQuantity -= quantity;
    }

    /**
     * Abstract method — each subclass defines its category label.
     * Demonstrates Abstraction.
     *
     * @return category string
     */
    public abstract String getCategory();

    /**
     * Abstract method — each subclass provides its own display format.
     * Demonstrates Polymorphism via method overriding.
     *
     * @return formatted product details string
     */
    public abstract String getDetails();

    @Override
    public String toString() {
        return String.format("[%s] %s - $%.2f (Stock: %d)", getCategory(), name, price, stockQuantity);
    }
}
