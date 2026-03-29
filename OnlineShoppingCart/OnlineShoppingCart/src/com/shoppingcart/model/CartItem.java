package com.shoppingcart.model;

/**
 * Represents a single line item in a shopping cart.
 * Demonstrates Composition — CartItem has-a Product.
 *
 * @author OOP Final Project Group
 * @version 1.0
 */
public class CartItem {

    private Product product;
    private int quantity;

    /**
     * Constructor for CartItem.
     *
     * @param product  the product being added
     * @param quantity quantity to add (must be >= 1)
     */
    public CartItem(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }
        setQuantity(quantity);
        this.product = product;
    }

    // Getters
    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }

    // Setter with validation
    public void setQuantity(int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1.");
        }
        this.quantity = quantity;
    }

    /**
     * Calculates the subtotal for this cart item.
     *
     * @return price * quantity
     */
    public double getSubtotal() {
        return product.getPrice() * quantity;
    }

    @Override
    public String toString() {
        return String.format("%-25s x%-3d @ $%-8.2f Subtotal: $%.2f",
            product.getName(), quantity, product.getPrice(), getSubtotal());
    }
}
