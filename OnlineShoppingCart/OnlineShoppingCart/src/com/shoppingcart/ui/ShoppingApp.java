package com.shoppingcart.ui;

import com.shoppingcart.model.*;
import com.shoppingcart.service.Catalog;
import com.shoppingcart.service.OrderService;
import com.shoppingcart.service.ShoppingCart;

import java.util.List;
import java.util.Scanner;

/**
 * Console-based UI for the Online Shopping Cart application.
 * Handles all user interactions via text menus.
 * Demonstrates use of Java Collections, try-catch exception handling,
 * and runtime Polymorphism.
 *
 * @author OOP Final Project Group
 * @version 1.0
 */
public class ShoppingApp {

    private Catalog catalog;
    private ShoppingCart cart;
    private OrderService orderService;
    private User currentUser;
    private Scanner scanner;

    /**
     * Constructor — initializes all services and loads sample data.
     */
    public ShoppingApp() {
        catalog = new Catalog();
        cart = new ShoppingCart();
        orderService = new OrderService();
        scanner = new Scanner(System.in);
        loadSampleData();
        createDemoUser();
    }

    /**
     * Populates the catalog with sample products across all categories.
     * Polymorphism is demonstrated: Product references hold subtype instances.
     */
    private void loadSampleData() {
        // Electronics
        catalog.addProduct(new Electronics("E001", "Samsung Galaxy S24", 899.99, 15,
            "Flagship Android smartphone", "Samsung", 24));
        catalog.addProduct(new Electronics("E002", "Sony WH-1000XM5 Headphones", 349.99, 20,
            "Noise-cancelling wireless headphones", "Sony", 12));
        catalog.addProduct(new Electronics("E003", "Apple MacBook Air M3", 1299.99, 8,
            "13-inch laptop with M3 chip", "Apple", 12));

        // Clothing
        catalog.addProduct(new Clothing("C001", "Classic Denim Jacket", 79.99, 30,
            "Timeless denim jacket for all seasons", "L", "Blue", "100% Denim"));
        catalog.addProduct(new Clothing("C002", "Running Sneakers Pro", 119.99, 25,
            "Lightweight running shoes", "M", "White/Black", "Mesh & Rubber"));
        catalog.addProduct(new Clothing("C003", "Wool Winter Coat", 199.99, 10,
            "Premium wool coat for winter", "XL", "Grey", "80% Wool, 20% Polyester"));

        // Food
        catalog.addProduct(new Food("F001", "Organic Green Tea (50 bags)", 14.99, 50,
            "Premium organic green tea", "2026-06-30", true, 0.1));
        catalog.addProduct(new Food("F002", "Extra Virgin Olive Oil 1L", 22.99, 40,
            "Cold-pressed extra virgin olive oil", "2026-03-15", true, 1.0));
        catalog.addProduct(new Food("F003", "Dark Chocolate 85% Cocoa", 8.99, 60,
            "Rich dark chocolate bar", "2025-12-01", false, 0.1));

        System.out.println("Catalog loaded with " + catalog.getTotalProducts() + " products.\n");
    }

    /**
     * Creates a demo user for the session.
     */
    private void createDemoUser() {
        currentUser = new User("U001", "Alex Johnson", "alex@example.com",
            "hashed_password_123", "123 Main Street, Springfield, IL 62701");
        System.out.println("Welcome, " + currentUser.getName() + "!\n");
    }

    /**
     * Launches the main application loop.
     */
    public void run() {
        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = getIntInput("Enter choice: ");
            switch (choice) {
                case 1 -> browseCatalog();
                case 2 -> searchProducts();
                case 3 -> addToCart();
                case 4 -> viewCart();
                case 5 -> removeFromCart();
                case 6 -> updateCartQuantity();
                case 7 -> applyDiscount();
                case 8 -> checkout();
                case 9 -> viewOrderHistory();
                case 0 -> {
                    System.out.println("Thank you for shopping with us! Goodbye.");
                    running = false;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();
    }

    /** Prints the main navigation menu. */
    private void printMainMenu() {
        System.out.println("\n" + "=".repeat(45));
        System.out.println("         ONLINE SHOPPING CART SYSTEM");
        System.out.println("=".repeat(45));
        System.out.println("  1. Browse All Products");
        System.out.println("  2. Search Products by Name");
        System.out.println("  3. Add Product to Cart");
        System.out.println("  4. View Cart");
        System.out.println("  5. Remove Product from Cart");
        System.out.println("  6. Update Cart Item Quantity");
        System.out.println("  7. Apply Discount Code");
        System.out.println("  8. Checkout / Place Order");
        System.out.println("  9. View Order History");
        System.out.println("  0. Exit");
        System.out.println("=".repeat(45));
    }

    /** Displays all products with polymorphic detail output. */
    private void browseCatalog() {
        catalog.displayAllProducts();
    }

    /** Searches catalog by keyword. */
    private void searchProducts() {
        System.out.print("Enter search keyword: ");
        String keyword = scanner.nextLine().trim();
        List<Product> results = catalog.searchByName(keyword);
        if (results.isEmpty()) {
            System.out.println("No products found for: " + keyword);
        } else {
            System.out.println("\nSearch results for \"" + keyword + "\":");
            for (Product p : results) {
                System.out.println("  [" + p.getProductId() + "] " + p.getDetails());
            }
        }
    }

    /** Handles adding a product to the cart. */
    private void addToCart() {
        catalog.displayAllProducts();
        System.out.print("Enter Product ID to add: ");
        String productId = scanner.nextLine().trim().toUpperCase();
        Product product = catalog.getProductById(productId);
        if (product == null) {
            System.out.println("Product not found: " + productId);
            return;
        }
        System.out.println("Available stock: " + product.getStockQuantity());
        int qty = getIntInput("Enter quantity: ");
        try {
            cart.addProduct(product, qty);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /** Displays the current cart contents. */
    private void viewCart() {
        cart.displayCart();
    }

    /** Removes a product from the cart. */
    private void removeFromCart() {
        cart.displayCart();
        System.out.print("Enter Product ID to remove: ");
        String productId = scanner.nextLine().trim().toUpperCase();
        cart.removeProduct(productId);
    }

    /** Updates quantity of a product in the cart. */
    private void updateCartQuantity() {
        cart.displayCart();
        System.out.print("Enter Product ID to update: ");
        String productId = scanner.nextLine().trim().toUpperCase();
        int newQty = getIntInput("Enter new quantity (0 to remove): ");
        try {
            cart.updateQuantity(productId, newQty);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /** Applies a discount to the cart. */
    private void applyDiscount() {
        System.out.println("Available discount codes:");
        System.out.println("  SAVE10  → 10% off");
        System.out.println("  SAVE20  → 20% off");
        System.out.println("  VIP30   → 30% off");
        System.out.print("Enter discount code: ");
        String code = scanner.nextLine().trim().toUpperCase();

        // Exception handling for invalid codes
        try {
            switch (code) {
                case "SAVE10" -> cart.setDiscountPercentage(10);
                case "SAVE20" -> cart.setDiscountPercentage(20);
                case "VIP30"  -> cart.setDiscountPercentage(30);
                default -> throw new IllegalArgumentException("Invalid discount code: " + code);
            }
            System.out.println("Discount applied: " + cart.getDiscountLabel());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /** Processes checkout and places the order. */
    private void checkout() {
        cart.displayCart();
        if (cart.isEmpty()) return;

        System.out.print("Confirm order? (yes/no): ");
        String confirm = scanner.nextLine().trim().toLowerCase();
        if (!confirm.equals("yes")) {
            System.out.println("Checkout cancelled.");
            return;
        }

        try {
            Order order = orderService.placeOrder(currentUser, cart);
            order.printReceipt();
        } catch (Exception e) {
            System.out.println("Order failed: " + e.getMessage());
        }
    }

    /** Shows the user's order history. */
    private void viewOrderHistory() {
        List<Order> orders = orderService.getOrdersByUser(currentUser.getUserId());
        if (orders.isEmpty()) {
            System.out.println("You have no orders yet.");
            return;
        }
        System.out.println("\n--- YOUR ORDER HISTORY ---");
        for (Order o : orders) {
            System.out.println(o);
        }
    }

    /**
     * Safely reads an integer from console input.
     *
     * @param prompt the prompt to display
     * @return parsed integer, or -1 on invalid input
     */
    private int getIntInput(String prompt) {
        System.out.print(prompt);
        try {
            String line = scanner.nextLine().trim();
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number entered.");
            return -1;
        }
    }

    /**
     * Application entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        ShoppingApp app = new ShoppingApp();
        app.run();
    }
}
