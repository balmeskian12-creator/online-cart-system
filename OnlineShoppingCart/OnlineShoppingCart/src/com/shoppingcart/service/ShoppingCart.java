package com.shoppingcart.service;

import com.shoppingcart.model.CartItem;
import com.shoppingcart.model.Discountable;
import com.shoppingcart.model.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Manages the user's shopping cart — add, remove, update, and view items.
 * Demonstrates Composition (has CartItems) and use of Java Collections (HashMap).
 * Implements Discountable interface.
 *
 * @author OOP Final Project Group
 * @version 1.0
 */
public class ShoppingCart implements Discountable {

    // HashMap to store cart items keyed by productId — Java Collections
    private Map<String, CartItem> cartItems;
    private double discountPercentage;

    /**
     * Default constructor. Initializes an empty cart with no discount.
     */
    public ShoppingCart() {
        this.cartItems = new HashMap<>();
        this.discountPercentage = 0.0;
    }

    /**
     * Adds a product to the cart. If already present, increases the quantity.
     *
     * @param product  product to add
     * @param quantity quantity to add
     * @throws IllegalArgumentException if quantity exceeds stock
     */
    public void addProduct(Product product, int quantity) {
        if (product == null) throw new IllegalArgumentException("Product cannot be null.");
        if (quantity < 1) throw new IllegalArgumentException("Quantity must be at least 1.");
        if (quantity > product.getStockQuantity()) {
            throw new IllegalArgumentException("Requested quantity exceeds available stock.");
        }

        // If product already in cart, update quantity
        if (cartItems.containsKey(product.getProductId())) {
            CartItem existing = cartItems.get(product.getProductId());
            int newQty = existing.getQuantity() + quantity;
            if (newQty > product.getStockQuantity()) {
                throw new IllegalArgumentException("Total quantity in cart would exceed available stock.");
            }
            existing.setQuantity(newQty);
        } else {
            cartItems.put(product.getProductId(), new CartItem(product, quantity));
        }
        System.out.println("Added to cart: " + product.getName() + " x" + quantity);
    }

    /**
     * Removes a product from the cart by product ID.
     *
     * @param productId the product to remove
     */
    public void removeProduct(String productId) {
        if (!cartItems.containsKey(productId)) {
            System.out.println("Product not found in cart.");
            return;
        }
        CartItem removed = cartItems.remove(productId);
        System.out.println("Removed from cart: " + removed.getProduct().getName());
    }

    /**
     * Updates the quantity of a cart item.
     *
     * @param productId product ID to update
     * @param newQty    new quantity
     */
    public void updateQuantity(String productId, int newQty) {
        if (!cartItems.containsKey(productId)) {
            System.out.println("Product not found in cart.");
            return;
        }
        if (newQty < 1) {
            removeProduct(productId);
            return;
        }
        CartItem item = cartItems.get(productId);
        if (newQty > item.getProduct().getStockQuantity()) {
            throw new IllegalArgumentException("New quantity exceeds available stock.");
        }
        item.setQuantity(newQty);
        System.out.println("Updated " + item.getProduct().getName() + " to quantity: " + newQty);
    }

    /**
     * Clears all items from the cart.
     */
    public void clearCart() {
        cartItems.clear();
        System.out.println("Cart cleared.");
    }

    /**
     * Checks whether the cart is empty.
     *
     * @return true if no items in cart
     */
    public boolean isEmpty() {
        return cartItems.isEmpty();
    }

    /**
     * Returns a list of all cart items.
     *
     * @return list of CartItem
     */
    public List<CartItem> getItems() {
        return new ArrayList<>(cartItems.values());
    }

    /**
     * Calculates the raw subtotal (before discount) of all cart items.
     *
     * @return raw total price
     */
    public double getSubtotal() {
        double total = 0;
        for (CartItem item : cartItems.values()) {
            total += item.getSubtotal();
        }
        return total;
    }

    /**
     * Calculates the final total after applying the current discount.
     *
     * @return discounted total
     */
    public double getFinalTotal() {
        return applyDiscount(getSubtotal(), discountPercentage);
    }

    /**
     * Sets the active discount percentage.
     *
     * @param discountPercentage value from 0.0 to 100.0
     */
    public void setDiscountPercentage(double discountPercentage) {
        if (discountPercentage < 0 || discountPercentage > 100) {
            throw new IllegalArgumentException("Discount must be between 0 and 100.");
        }
        this.discountPercentage = discountPercentage;
    }

    public double getDiscountPercentage() { return discountPercentage; }

    /**
     * Displays all items currently in the cart.
     */
    public void displayCart() {
        if (cartItems.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }
        System.out.println("\n" + "=".repeat(65));
        System.out.println("                   YOUR SHOPPING CART");
        System.out.println("=".repeat(65));
        for (CartItem item : cartItems.values()) {
            System.out.println("  " + item);
        }
        System.out.println("-".repeat(65));
        System.out.printf("  Subtotal          : $%.2f%n", getSubtotal());
        if (discountPercentage > 0) {
            System.out.printf("  Discount (%s)  : -$%.2f%n", getDiscountLabel(),
                getSubtotal() - getFinalTotal());
        }
        System.out.printf("  TOTAL              : $%.2f%n", getFinalTotal());
        System.out.println("=".repeat(65));
    }

    // ---- Discountable interface implementation ----

    /**
     * Applies a percentage discount to a price.
     * Implements Discountable — Polymorphism through interface contract.
     *
     * @param originalPrice price before discount
     * @param discountPct   percentage (e.g., 10 = 10%)
     * @return discounted price
     */
    @Override
    public double applyDiscount(double originalPrice, double discountPct) {
        return originalPrice * (1.0 - discountPct / 100.0);
    }

    /**
     * Returns the label of the active discount.
     */
    @Override
    public String getDiscountLabel() {
        return String.format("%.0f%%", discountPercentage);
    }
}
