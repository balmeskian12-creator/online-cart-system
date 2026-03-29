package com.shoppingcart.model;

/**
 * Represents a Clothing product. Extends Product.
 * Demonstrates Inheritance and Polymorphism.
 *
 * @author OOP Final Project Group
 * @version 1.0
 */
public class Clothing extends Product {

    private String size;
    private String color;
    private String material;

    /**
     * Constructor for Clothing.
     *
     * @param productId     unique identifier
     * @param name          product name
     * @param price         price
     * @param stockQuantity available stock
     * @param description   description
     * @param size          clothing size (e.g., S, M, L, XL)
     * @param color         color
     * @param material      fabric material
     */
    public Clothing(String productId, String name, double price, int stockQuantity,
                    String description, String size, String color, String material) {
        super(productId, name, price, stockQuantity, description);
        setSize(size);
        setColor(color);
        setMaterial(material);
    }

    // Getters
    public String getSize() { return size; }
    public String getColor() { return color; }
    public String getMaterial() { return material; }

    // Setters with validation
    public void setSize(String size) {
        if (size == null || size.trim().isEmpty()) {
            throw new IllegalArgumentException("Size cannot be empty.");
        }
        this.size = size.trim().toUpperCase();
    }

    public void setColor(String color) {
        if (color == null || color.trim().isEmpty()) {
            throw new IllegalArgumentException("Color cannot be empty.");
        }
        this.color = color.trim();
    }

    public void setMaterial(String material) {
        this.material = (material != null) ? material.trim() : "N/A";
    }

    /**
     * Returns category label — Polymorphism.
     */
    @Override
    public String getCategory() {
        return "Clothing";
    }

    /**
     * Returns formatted details including size and color — Polymorphism.
     */
    @Override
    public String getDetails() {
        return String.format(
            "%-12s | %-25s | Size: %-4s | Color: %-10s | Material: %-10s | $%.2f | Stock: %d",
            getCategory(), getName(), size, color, material, getPrice(), getStockQuantity()
        );
    }
}
