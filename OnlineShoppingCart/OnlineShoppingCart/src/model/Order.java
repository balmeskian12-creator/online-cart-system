package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.ArrayList;

/**
 * Represents a placed order.
 * Demonstrates COMPOSITION: Order contains a snapshot of CartItems.
 * ASSOCIATION: Order is linked to a User.
 */
public class Order {

    /** Possible order statuses. */
    public enum OrderStatus {
        PENDING, CONFIRMED, SHIPPED, DELIVERED, CANCELLED
    }

    private String orderId;
    private User customer;                    // Association: order belongs to a user
    private List<CartItem> orderedItems;      // Composition: snapshot of items at order time
    private double totalAmount;
    private OrderStatus status;
    private LocalDateTime orderDate;
    private String deliveryAddress;

    /**
     * Creates an Order from the user's current cart.
     * @param orderId    unique order ID
     * @param customer   the purchasing user
     * @param cart       the cart being checked out
     */
    public Order(String orderId, User customer, ShoppingCart cart) {
        this.orderId = orderId;
        this.customer = customer;
        this.orderedItems = new ArrayList<>(cart.getItems()); // snapshot
        this.totalAmount = cart.getFinalTotal();
        this.status = OrderStatus.PENDING;
        this.orderDate = LocalDateTime.now();
        this.deliveryAddress = customer.getAddress();
    }

    // ===================== Getters =====================

    /** @return order ID */
    public String getOrderId() { return orderId; }

    /** @return the customer */
    public User getCustomer() { return customer; }

    /** @return list of ordered items */
    public List<CartItem> getOrderedItems() { return new ArrayList<>(orderedItems); }

    /** @return total amount paid */
    public double getTotalAmount() { return totalAmount; }

    /** @return current order status */
    public OrderStatus getStatus() { return status; }

    /** @return date and time of order */
    public LocalDateTime getOrderDate() { return orderDate; }

    /** @return delivery address */
    public String getDeliveryAddress() { return deliveryAddress; }

    /**
     * Updates the order status.
     * @param newStatus new status
     */
    public void setStatus(OrderStatus newStatus) {
        this.status = newStatus;
        System.out.println("[Order " + orderId + "] Status updated to: " + newStatus);
    }

    /**
     * Prints a formatted order receipt.
     */
    public void printOrderSummary() {
        System.out.println("==========================================");
        System.out.println("           ORDER CONFIRMATION");
        System.out.println("==========================================");
        System.out.println("  Order ID   : " + orderId);
        System.out.println("  Customer   : " + customer.getUsername());
        System.out.println("  Date       : " + orderDate.format(DateTimeFormatter.ofPattern("MMM dd, yyyy HH:mm")));
        System.out.println("  Deliver to : " + deliveryAddress);
        System.out.println("  Status     : " + status);
        System.out.println("------------------------------------------");
        for (CartItem item : orderedItems) {
            System.out.println("  " + item);
        }
        System.out.println("------------------------------------------");
        System.out.printf("  TOTAL PAID : PHP %.2f%n", totalAmount);
        System.out.println("==========================================");
    }

    @Override
    public String toString() {
        return String.format("Order[%s | %s | PHP %.2f | %s]",
            orderId, customer.getUsername(), totalAmount, status);
    }
}
