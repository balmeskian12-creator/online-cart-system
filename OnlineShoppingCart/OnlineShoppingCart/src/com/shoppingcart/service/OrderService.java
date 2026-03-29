package com.shoppingcart.service;

import com.shoppingcart.model.CartItem;
import com.shoppingcart.model.Order;
import com.shoppingcart.model.User;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Handles order placement and order history tracking.
 * Demonstrates use of Java Collections (HashMap, ArrayList) and exception handling.
 *
 * @author OOP Final Project Group
 * @version 1.0
 */
public class OrderService {

    // Stores all placed orders by orderId — Java Collections
    private Map<String, Order> orderHistory;
    private int orderCounter;

    /**
     * Default constructor.
     */
    public OrderService() {
        this.orderHistory = new HashMap<>();
        this.orderCounter = 1000;
    }

    /**
     * Places an order for the given user using their current cart.
     * Reduces stock of each product and clears the cart on success.
     *
     * @param user the user placing the order
     * @param cart the user's shopping cart
     * @return the created Order
     * @throws Exception if cart is empty or stock issues occur
     */
    public Order placeOrder(User user, ShoppingCart cart) throws Exception {
        if (cart.isEmpty()) {
            throw new Exception("Cannot place order: cart is empty.");
        }

        List<CartItem> items = cart.getItems();

        // Validate stock before placing order — exception handling
        try {
            for (CartItem item : items) {
                if (item.getQuantity() > item.getProduct().getStockQuantity()) {
                    throw new Exception("Insufficient stock for: " + item.getProduct().getName());
                }
            }
        } catch (Exception e) {
            System.out.println("Order failed: " + e.getMessage());
            throw e;
        }

        // Deduct stock
        for (CartItem item : items) {
            item.getProduct().reduceStock(item.getQuantity());
        }

        String orderId = "ORD-" + (++orderCounter);
        String today = LocalDate.now().toString();

        Order order = new Order(orderId, user, items, today);
        orderHistory.put(orderId, order);

        // Clear the cart after successful order
        cart.clearCart();

        System.out.println("\nOrder placed successfully! Order ID: " + orderId);
        return order;
    }

    /**
     * Retrieves an order by its ID.
     *
     * @param orderId the order ID
     * @return the Order, or null if not found
     */
    public Order getOrderById(String orderId) {
        return orderHistory.get(orderId);
    }

    /**
     * Returns all orders placed by a specific user.
     *
     * @param userId the user's ID
     * @return list of that user's orders
     */
    public List<Order> getOrdersByUser(String userId) {
        List<Order> result = new ArrayList<>();
        for (Order order : orderHistory.values()) {
            if (order.getUser().getUserId().equals(userId)) {
                result.add(order);
            }
        }
        return result;
    }

    /**
     * Updates the status of an existing order.
     *
     * @param orderId   ID of the order to update
     * @param newStatus new status to set
     */
    public void updateOrderStatus(String orderId, Order.OrderStatus newStatus) {
        Order order = orderHistory.get(orderId);
        if (order == null) {
            System.out.println("Order not found: " + orderId);
            return;
        }
        order.setStatus(newStatus);
        System.out.println("Order " + orderId + " status updated to: " + newStatus);
    }

    /**
     * Displays all orders in the system.
     */
    public void displayAllOrders() {
        if (orderHistory.isEmpty()) {
            System.out.println("No orders placed yet.");
            return;
        }
        System.out.println("\n--- ORDER HISTORY ---");
        for (Order o : orderHistory.values()) {
            System.out.println(o);
        }
    }
}
