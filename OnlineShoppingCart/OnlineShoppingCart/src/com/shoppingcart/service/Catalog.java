package com.shoppingcart.service;

import com.shoppingcart.model.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Manages the product catalog — stores, retrieves, and searches all products.
 * Demonstrates use of Java Collections (HashMap, ArrayList).
 *
 * @author OOP Final Project Group
 * @version 1.0
 */
public class Catalog {

    // HashMap for O(1) product lookup by ID — Java Collections
    private Map<String, Product> productMap;

    /**
     * Default constructor. Initializes an empty catalog.
     */
    public Catalog() {
        this.productMap = new HashMap<>();
    }

    /**
     * Adds a product to the catalog.
     *
     * @param product the product to add
     * @throws IllegalArgumentException if product is null or already exists
     */
    public void addProduct(Product product) {
        if (product == null) throw new IllegalArgumentException("Product cannot be null.");
        if (productMap.containsKey(product.getProductId())) {
            throw new IllegalArgumentException("Product ID already exists: " + product.getProductId());
        }
        productMap.put(product.getProductId(), product);
    }

    /**
     * Removes a product from the catalog by ID.
     *
     * @param productId ID of the product to remove
     */
    public void removeProduct(String productId) {
        if (!productMap.containsKey(productId)) {
            System.out.println("Product not found in catalog: " + productId);
            return;
        }
        productMap.remove(productId);
        System.out.println("Removed product: " + productId);
    }

    /**
     * Retrieves a product by its ID.
     *
     * @param productId product ID
     * @return the Product, or null if not found
     */
    public Product getProductById(String productId) {
        return productMap.get(productId);
    }

    /**
     * Returns all products in the catalog.
     *
     * @return list of all products
     */
    public List<Product> getAllProducts() {
        return new ArrayList<>(productMap.values());
    }

    /**
     * Searches for products whose name contains the given keyword (case-insensitive).
     *
     * @param keyword search keyword
     * @return list of matching products
     */
    public List<Product> searchByName(String keyword) {
        List<Product> results = new ArrayList<>();
        for (Product p : productMap.values()) {
            if (p.getName().toLowerCase().contains(keyword.toLowerCase())) {
                results.add(p);
            }
        }
        return results;
    }

    /**
     * Returns all products belonging to a specific category.
     *
     * @param category category to filter by (e.g., "Electronics")
     * @return list of products in that category
     */
    public List<Product> getByCategory(String category) {
        List<Product> results = new ArrayList<>();
        for (Product p : productMap.values()) {
            if (p.getCategory().equalsIgnoreCase(category)) {
                results.add(p);
            }
        }
        return results;
    }

    /**
     * Displays all products in the catalog using polymorphic getDetails().
     * Demonstrates runtime Polymorphism — parent-type reference calls child method.
     */
    public void displayAllProducts() {
        if (productMap.isEmpty()) {
            System.out.println("No products in catalog.");
            return;
        }
        System.out.println("\n" + "=".repeat(90));
        System.out.println("                              PRODUCT CATALOG");
        System.out.println("=".repeat(90));
        for (Product p : productMap.values()) {
            // Polymorphism: p is type Product but calls the correct subclass getDetails()
            System.out.println("  [" + p.getProductId() + "] " + p.getDetails());
        }
        System.out.println("=".repeat(90));
    }

    /**
     * Returns the total number of products in the catalog.
     *
     * @return product count
     */
    public int getTotalProducts() {
        return productMap.size();
    }
}
