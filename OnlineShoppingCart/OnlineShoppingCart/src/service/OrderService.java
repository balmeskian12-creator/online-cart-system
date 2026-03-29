package service;

import model.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Service class for order management.
 * Handles checkout logic, order history, and status tracking.
 * Demonstrates exception handling and Java Collections usage.
 */
public class OrderService {

    private Map<String, Order> orders;       // orderId -> Order
    private CatalogService catalog;
    private int orderCounter;

    /**
     * Constructs the OrderService with a reference to CatalogService.
     * @param catalog the product catalog (for stock management)
     */
    public OrderService(CatalogService catalog) {
        this.orders = new HashMap<>();
        this.catalog = catalog;
        this.orderCounter = 1000;
    }

    /**
     * Processes checkout for a user's cart.
     * Validates stock, reduces inventory, creates an order, and clears the cart.
     *
     * @param user the user checking out
     * @return the created Order, or null if checkout failed
     */
    public Order checkout(User user) {
        ShoppingCart cart = user.getCart();

        // Validate cart is not empty
        if (cart.getItemCount() == 0) {
            System.out.println("[Order] Cannot checkout: cart is empty.");
            return null;
        }

        // Validate stock for all items
        try {
            for (CartItem item : cart.getItems()) {
                Product p = catalog.getProduct(item.getProduct().getProductId());
                if (item.getQuantity() > p.getStock()) {
                    throw new IllegalStateException(
                        "Insufficient stock for: " + p.getName() +
                        " (requested: " + item.getQuantity() + ", available: " + p.getStock() + ")"
                    );
                }
            }
        } catch (IllegalStateException e) {
            System.out.println("[Order] Checkout failed: " + e.getMessage());
            return null;
        } catch (IllegalArgumentException e) {
            System.out.println("[Order] Product error: " + e.getMessage());
            return null;
        }

        // Generate order ID
        String orderId = "ORD-" + (++orderCounter);

        // Create the order
        Order order = new Order(orderId, user, cart);

        // Reduce stock for each purchased item
        for (CartItem item : cart.getItems()) {
            catalog.reduceStock(item.getProduct().getProductId(), item.getQuantity());
        }

        // Store the order and clear the cart
        orders.put(orderId, order);
        cart.clearCart();

        order.setStatus(Order.OrderStatus.CONFIRMED);
        System.out.println("[Order] Checkout successful! Order ID: " + orderId);
        return order;
    }

    /**
     * Retrieves an order by its ID.
     * @param orderId the order ID
     * @return the order
     */
    public Order getOrder(String orderId) {
        Order o = orders.get(orderId);
        if (o == null) throw new IllegalArgumentException("Order not found: " + orderId);
        return o;
    }

    /**
     * Returns all orders placed by a given user.
     * @param userId the user's ID
     * @return list of that user's orders
     */
    public List<Order> getOrdersByUser(String userId) {
        List<Order> result = new ArrayList<>();
        for (Order o : orders.values()) {
            if (o.getCustomer().getUserId().equals(userId)) {
                result.add(o);
            }
        }
        return result;
    }

    /**
     * Cancels an order (only if PENDING or CONFIRMED).
     * @param orderId order to cancel
     * @return true if cancelled successfully
     */
    public boolean cancelOrder(String orderId) {
        try {
            Order order = getOrder(orderId);
            if (order.getStatus() == Order.OrderStatus.PENDING ||
                order.getStatus() == Order.OrderStatus.CONFIRMED) {
                order.setStatus(Order.OrderStatus.CANCELLED);
                // Restore stock
                for (CartItem item : order.getOrderedItems()) {
                    Product p = item.getProduct();
                    p.setStock(p.getStock() + item.getQuantity());
                }
                return true;
            } else {
                System.out.println("[Order] Cannot cancel order in status: " + order.getStatus());
                return false;
            }
        } catch (IllegalArgumentException e) {
            System.out.println("[Order] " + e.getMessage());
            return false;
        }
    }

    /**
     * Updates the shipping status of an order.
     * @param orderId   order to update
     * @param newStatus new status to set
     */
    public void updateOrderStatus(String orderId, Order.OrderStatus newStatus) {
        try {
            Order order = getOrder(orderId);
            order.setStatus(newStatus);
        } catch (IllegalArgumentException e) {
            System.out.println("[Order] " + e.getMessage());
        }
    }

    /** @return total number of orders placed */
    public int getTotalOrders() { return orders.size(); }

    /**
     * Prints a summary of all orders in the system.
     */
    public void printAllOrders() {
        System.out.println("========================================");
        System.out.println("         ALL ORDERS");
        System.out.println("========================================");
        if (orders.isEmpty()) {
            System.out.println("  No orders placed yet.");
        } else {
            orders.values().forEach(o -> System.out.println("  " + o));
        }
        System.out.println("========================================");
    }
}
