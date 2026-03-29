package ui;

import model.*;
import service.*;
import util.DataSeeder;

import java.util.List;
import java.util.Scanner;

/**
 * Console-based user interface for the Online Shopping Cart.
 * Provides a text-driven menu system.
 * Demonstrates exception handling with try-catch throughout.
 */
public class ConsoleUI {

    private final CatalogService catalogService;
    private final OrderService orderService;
    private final UserService userService;
    private final Scanner scanner;
    private User currentUser;

    /**
     * Constructs the ConsoleUI and wires up all services.
     */
    public ConsoleUI() {
        this.catalogService = new CatalogService();
        this.orderService = new OrderService(catalogService);
        this.userService = new UserService();
        this.scanner = new Scanner(System.in);
        this.currentUser = null;

        // Seed sample data
        DataSeeder.seedCatalog(catalogService);
    }

    /**
     * Launches the application main loop.
     */
    public void start() {
        System.out.println("========================================");
        System.out.println("     SHOPWISE — Online Shopping Cart");
        System.out.println("         OOP Final Project — Java");
        System.out.println("========================================");

        boolean running = true;
        while (running) {
            if (currentUser == null) {
                running = showAuthMenu();
            } else {
                running = showMainMenu();
            }
        }

        System.out.println("\nThank you for shopping with ShopWise! Goodbye.");
        scanner.close();
    }

    // ===================== Auth Menu =====================

    /**
     * Displays the authentication menu (login/register).
     * @return false if user chooses to exit
     */
    private boolean showAuthMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.println("0. Exit");
        System.out.print("Choose: ");

        String choice = scanner.nextLine().trim();
        switch (choice) {
            case "1" -> handleLogin();
            case "2" -> handleRegister();
            case "0" -> { return false; }
            default -> System.out.println("Invalid option.");
        }
        return true;
    }

    /** Handles login input and authentication. */
    private void handleLogin() {
        System.out.print("Username: ");
        String username = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();

        try {
            currentUser = userService.login(username, password);
            System.out.println("Welcome back, " + currentUser.getUsername() + "!");
        } catch (IllegalArgumentException | SecurityException e) {
            System.out.println("[Error] " + e.getMessage());
        }
    }

    /** Handles registration input. */
    private void handleRegister() {
        System.out.print("Username: ");
        String username = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();
        System.out.print("Delivery Address: ");
        String address = scanner.nextLine().trim();

        try {
            currentUser = userService.register(username, email, password, address);
            System.out.println("Account created! Welcome, " + currentUser.getUsername() + "!");
        } catch (IllegalArgumentException e) {
            System.out.println("[Error] " + e.getMessage());
        }
    }

    // ===================== Main Shopping Menu =====================

    /**
     * Displays the main shopping menu for logged-in users.
     * @return false to exit
     */
    private boolean showMainMenu() {
        System.out.println("\n--- Shopping Menu [" + currentUser.getUsername() + "] ---");
        System.out.println("1. Browse All Products");
        System.out.println("2. Search Products");
        System.out.println("3. Browse by Category");
        System.out.println("4. View My Cart");
        System.out.println("5. Add to Cart");
        System.out.println("6. Remove from Cart");
        System.out.println("7. Apply Promo Code");
        System.out.println("8. Checkout");
        System.out.println("9. My Order History");
        System.out.println("L. Logout");
        System.out.println("0. Exit");
        System.out.print("Choose: ");

        String choice = scanner.nextLine().trim().toUpperCase();
        switch (choice) {
            case "1" -> catalogService.printCatalog();
            case "2" -> handleSearch();
            case "3" -> handleCategoryBrowse();
            case "4" -> currentUser.getCart().printCart();
            case "5" -> handleAddToCart();
            case "6" -> handleRemoveFromCart();
            case "7" -> handlePromoCode();
            case "8" -> handleCheckout();
            case "9" -> handleOrderHistory();
            case "L" -> {
                System.out.println("Logged out. See you next time, " + currentUser.getUsername() + "!");
                currentUser = null;
            }
            case "0" -> { return false; }
            default -> System.out.println("Invalid option.");
        }
        return true;
    }

    /** Handles product name search. */
    private void handleSearch() {
        System.out.print("Search keyword: ");
        String keyword = scanner.nextLine().trim();
        List<Product> results = catalogService.searchByName(keyword);
        if (results.isEmpty()) {
            System.out.println("No products found for: " + keyword);
        } else {
            results.forEach(p -> System.out.println("  " + p.getDescription()));
        }
    }

    /** Handles category-based browsing. */
    private void handleCategoryBrowse() {
        System.out.println("Categories: Electronics | Clothing | Food | Books");
        System.out.print("Enter category: ");
        String category = scanner.nextLine().trim();
        List<Product> results = catalogService.getByCategory(category);
        if (results.isEmpty()) {
            System.out.println("No products in category: " + category);
        } else {
            results.forEach(p -> System.out.println("  " + p.getDescription()));
        }
    }

    /** Handles adding a product to the cart. */
    private void handleAddToCart() {
        System.out.print("Product ID: ");
        String productId = scanner.nextLine().trim();
        System.out.print("Quantity: ");
        String qtyStr = scanner.nextLine().trim();

        try {
            Product product = catalogService.getProduct(productId);
            int qty = Integer.parseInt(qtyStr);
            currentUser.getCart().addProduct(product, qty);
        } catch (NumberFormatException  e) { //Specific first!
            System.out.println("[Error] " + e.getMessage());
        } catch (IllegalArgumentException e) { //General second!
            System.out.println("[Error]" + e.getMessage());
        }
    }

    /** Handles removing a product from the cart. */
    private void handleRemoveFromCart() {
        System.out.print("Product ID to remove: ");
        String productId = scanner.nextLine().trim();
        boolean removed = currentUser.getCart().removeProduct(productId);
        System.out.println(removed ? "Removed from cart." : "Product not found in cart.");
    }

    /** Handles promo code entry. */
    private void handlePromoCode() {
        System.out.println("Available codes: SAVE10, WELCOME20, FLASH30");
        System.out.print("Enter promo code: ");
        String code = scanner.nextLine().trim();
        currentUser.getCart().setPromoCode(code);
        System.out.println("Promo code applied: " + code);  
        currentUser.getCart().printCart();
    }

    /** Handles checkout process. */
    private void handleCheckout() {
        currentUser.getCart().printCart();
        System.out.print("Confirm checkout? (Y/N): ");
        String confirm = scanner.nextLine().trim().toUpperCase();
        if (confirm.equals("Y")) {
            Order order = orderService.checkout(currentUser);
            if (order != null) {
                order.printOrderSummary();
            }
        } else {
            System.out.println("Checkout cancelled.");
        }
    }

    /** Displays the user's past orders. */
    private void handleOrderHistory() {
        List<Order> orders = orderService.getOrdersByUser(currentUser.getUserId());
        if (orders.isEmpty()) {
            System.out.println("No orders placed yet.");
        } else {
            System.out.println("\n--- Your Order History ---");
            orders.forEach(Order::printOrderSummary);
        }
    }
}
