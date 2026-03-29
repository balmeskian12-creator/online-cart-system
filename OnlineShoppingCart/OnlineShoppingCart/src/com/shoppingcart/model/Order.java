package com.shoppingcart.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a placed order in the shopping system.
 * Demonstrates Composition — Order has-a list of CartItems and a User.
 *
 * @author OOP Final Project Group
 * @version 1.0
 */
public class Order {

    /** Enum for order status tracking */
    public enum OrderStatus {
        PENDING, CONFIRMED, SHIPPED, DELIVERED, CANCELLED
    }

    private String orderId;
    private User user;
    private List<CartItem> items;
    private OrderStatus status;
    private String orderDate;
    private double totalAmount;

    /**
     * Constructor for Order.
     *
     * @param orderId   unique order identifier
     * @param user      the user who placed the order
     * @param items     list of cart items in the order
     * @param orderDate date of the order
     */
    public Order(String orderId, User user, List<CartItem> items, String orderDate) {
        setOrderId(orderId);
        if (user == null) throw new IllegalArgumentException("User cannot be null.");
        if (items == null || items.isEmpty()) throw new IllegalArgumentException("Order must have at least one item.");
        this.user = user;
        this.items = new ArrayList<>(items); // defensive copy
        this.orderDate = orderDate;
        this.status = OrderStatus.PENDING;
        this.totalAmount = calculateTotal();
    }

    // Getters
    public String getOrderId() { return orderId; }
    public User getUser() { return user; }
    public List<CartItem> getItems() { return new ArrayList<>(items); }
    public OrderStatus getStatus() { return status; }
    public String getOrderDate() { return orderDate; }
    public double getTotalAmount() { return totalAmount; }

    // Setter with validation
    public void setOrderId(String orderId) {
        if (orderId == null || orderId.trim().isEmpty()) {
            throw new IllegalArgumentException("Order ID cannot be empty.");
        }
        this.orderId = orderId.trim();
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    /**
     * Calculates the total amount of all cart items.
     *
     * @return total price
     */
    private double calculateTotal() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    /**
     * Prints a formatted receipt for this order.
     */
    public void printReceipt() {
        System.out.println("=".repeat(65));
        System.out.println("                  ORDER RECEIPT");
        System.out.println("=".repeat(65));
        System.out.printf("Order ID   : %s%n", orderId);
        System.out.printf("Customer   : %s%n", user.getName());
        System.out.printf("Address    : %s%n", user.getAddress());
        System.out.printf("Date       : %s%n", orderDate);
        System.out.printf("Status     : %s%n", status);
        System.out.println("-".repeat(65));
        for (CartItem item : items) {
            System.out.println("  " + item);
        }
        System.out.println("-".repeat(65));
        System.out.printf("%-45s TOTAL: $%.2f%n", "", totalAmount);
        System.out.println("=".repeat(65));
    }

    @Override
    public String toString() {
        return String.format("Order[%s] by %s on %s | Status: %s | Total: $%.2f",
            orderId, user.getName(), orderDate, status, totalAmount);
    }
}
