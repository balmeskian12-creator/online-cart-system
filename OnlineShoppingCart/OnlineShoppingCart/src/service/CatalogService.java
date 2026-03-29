package service;

import model.Product;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Service class managing the product catalog.
 * Demonstrates Java Collections (HashMap, ArrayList).
 * Uses ENCAPSULATION to protect the internal product map.
 */
public class CatalogService {

    private Map<String, Product> catalog;  // productId -> Product

    /** Constructs an empty catalog. */
    public CatalogService() {
        this.catalog = new HashMap<>();
    }

    /**
     * Adds a product to the catalog.
     * @param product product to add
     */
    public void addProduct(Product product) {
        if (catalog.containsKey(product.getProductId())) {
            System.out.println("[Catalog] Product ID already exists: " + product.getProductId());
            return;
        }
        catalog.put(product.getProductId(), product);
    }

    /**
     * Removes a product from the catalog by ID.
     * @param productId ID to remove
     * @return true if removed
     */
    public boolean removeProduct(String productId) {
        return catalog.remove(productId) != null;
    }

    /**
     * Retrieves a product by its ID.
     * Throws an exception if not found (exception handling demonstration).
     * @param productId the product ID
     * @return the product
     */
    public Product getProduct(String productId) {
        Product p = catalog.get(productId);
        if (p == null) {
            throw new IllegalArgumentException("[Catalog] Product not found: " + productId);
        }
        return p;
    }

    /**
     * Searches for products whose name contains the given keyword (case-insensitive).
     * @param keyword search term
     * @return matching products
     */
    public List<Product> searchByName(String keyword) {
        String lower = keyword.toLowerCase();
        return catalog.values().stream()
            .filter(p -> p.getName().toLowerCase().contains(lower))
            .collect(Collectors.toList());
    }

    /**
     * Returns all products in a given category.
     * @param category the category name
     * @return list of products
     */
    public List<Product> getByCategory(String category) {
        return catalog.values().stream()
            .filter(p -> p.getCategory().equalsIgnoreCase(category))
            .collect(Collectors.toList());
    }

    /**
     * Returns all available (in-stock) products.
     * @return available products
     */
    public List<Product> getAvailableProducts() {
        return catalog.values().stream()
            .filter(Product::isAvailable)
            .collect(Collectors.toList());
    }

    /**
     * Returns all products, sorted by price (ascending).
     * @return sorted product list
     */
    public List<Product> getAllSortedByPrice() {
        return catalog.values().stream()
            .sorted((a, b) -> Double.compare(a.getPrice(), b.getPrice()))
            .collect(Collectors.toList());
    }

    /**
     * Updates stock after a purchase. Reduces stock by sold quantity.
     * @param productId product whose stock to reduce
     * @param quantity  amount sold
     */
    public void reduceStock(String productId, int quantity) {
        try {
            Product p = getProduct(productId);
            if (p.getStock() < quantity) {
                throw new IllegalStateException("Insufficient stock for: " + p.getName());
            }
            p.setStock(p.getStock() - quantity);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("[Catalog] Stock error: " + e.getMessage());
        }
    }

    /** @return total number of products in catalog */
    public int getCatalogSize() { return catalog.size(); }

    /**
     * Prints the entire catalog in a formatted list.
     * POLYMORPHISM: calls getDescription() on each Product subclass.
     */
    public void printCatalog() {
        System.out.println("========================================");
        System.out.println("         PRODUCT CATALOG");
        System.out.println("========================================");
        if (catalog.isEmpty()) {
            System.out.println("  (No products available)");
        } else {
            catalog.values().stream()
                .sorted((a, b) -> a.getCategory().compareTo(b.getCategory()))
                .forEach(p -> System.out.println("  " + p.getDescription()));
        }
        System.out.println("========================================");
    }
}
