package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Represents a food/grocery product.
 * Demonstrates INHERITANCE from Product and POLYMORPHISM via method overriding.
 * Includes expiry date logic and freshness-based discounting.
 */
public class Food extends Product {

    private LocalDate expiryDate;
    private boolean isOrganic;

    /**
     * Constructs a Food product.
     * @param productId  unique ID
     * @param name       product name
     * @param price      price
     * @param stock      available stock
     * @param expiryDate expiration date
     * @param isOrganic  whether the product is organic
     */
    public Food(String productId, String name, double price, int stock,
                LocalDate expiryDate, boolean isOrganic) {
        super(productId, name, price, stock, "Food");
        this.expiryDate = expiryDate;
        this.isOrganic = isOrganic;
    }

    /** @return the expiry date */
    public LocalDate getExpiryDate() { return expiryDate; }

    /** @return true if organic */
    public boolean isOrganic() { return isOrganic; }

    /**
     * Checks if the product is expired.
     * @return true if past expiry date
     */
    public boolean isExpired() {
        return LocalDate.now().isAfter(expiryDate);
    }

    /**
     * Food gets a 15% discount if expiry is within 3 days; otherwise 3%.
     * POLYMORPHISM: overrides abstract method from Product.
     * @return discounted price
     */
    @Override
    public double getDiscountedPrice() {
        long daysUntilExpiry = java.time.temporal.ChronoUnit.DAYS.between(LocalDate.now(), expiryDate);
        double discount = (daysUntilExpiry <= 3) ? 0.15 : 0.03;
        return getPrice() * (1 - discount);
    }

    /**
     * POLYMORPHISM: overrides abstract method from Product.
     * @return formatted product description
     */
    @Override
    public String getDescription() {
        String organic = isOrganic ? " [ORGANIC]" : "";
        String expiry = expiryDate.format(DateTimeFormatter.ofPattern("MMM dd, yyyy"));
        return String.format(
            "Food%s | %s | PHP %.2f (discounted: PHP %.2f) | Expiry: %s",
            organic, getName(), getPrice(), getDiscountedPrice(), expiry
        );
    }

    @Override
    public String toString() {
        return super.toString() + " [Food | Expires: " + expiryDate + (isOrganic ? " | Organic" : "") + "]";
    }
}
