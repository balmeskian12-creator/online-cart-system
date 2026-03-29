package util;

import model.*;
import service.CatalogService;
import java.time.LocalDate;

/**
 * Utility class that seeds the catalog with sample product data.
 * Used for demonstration and testing purposes.
 */
public class DataSeeder {

    /** Private constructor — utility class. */
    private DataSeeder() {}

    /**
     * Seeds the given CatalogService with sample products covering all categories.
     * @param catalog the catalog to populate
     */
    public static void seedCatalog(CatalogService catalog) {
        // Electronics
        catalog.addProduct(new Electronics("E001", "Samsung Galaxy S24", 54999.00, 20, "Samsung", 24));
        catalog.addProduct(new Electronics("E002", "Sony WH-1000XM5 Headphones", 18500.00, 15, "Sony", 12));
        catalog.addProduct(new Electronics("E003", "Logitech MX Master 3 Mouse", 4800.00, 30, "Logitech", 12));
        catalog.addProduct(new Electronics("E004", "JBL Flip 6 Speaker", 5500.00, 25, "JBL", 12));

        // Clothing
        catalog.addProduct(new Clothing("C001", "Uniqlo Dry-EX T-Shirt", 590.00, 50, "M", "Polyester"));
        catalog.addProduct(new Clothing("C002", "Levi's 511 Slim Jeans", 3200.00, 30, "32x30", "Denim"));
        catalog.addProduct(new Clothing("C003", "Nike Air Max 270", 6995.00, 20, "42", "Mesh/Rubber"));

        // Food
        catalog.addProduct(new Food("F001", "Organic Brown Rice 5kg", 350.00, 100,
            LocalDate.now().plusDays(180), true));
        catalog.addProduct(new Food("F002", "Fresh Strawberries 250g", 120.00, 40,
            LocalDate.now().plusDays(2), false)); // Near expiry — 15% off
        catalog.addProduct(new Food("F003", "Oishi Prawn Crackers", 45.00, 200,
            LocalDate.now().plusDays(365), false));

        // Books
        catalog.addProduct(new Book("B001", "Clean Code", 850.00, 25,
            "Robert C. Martin", "978-0132350884", "Programming"));
        catalog.addProduct(new Book("B002", "Atomic Habits", 750.00, 40,
            "James Clear", "978-0735211292", "Self-Help"));
        catalog.addProduct(new Book("B003", "Head First Java", 1100.00, 20,
            "Kathy Sierra", "978-0596009205", "Programming"));

        System.out.println("[Seeder] Catalog loaded with " + catalog.getCatalogSize() + " products.");
    }
}