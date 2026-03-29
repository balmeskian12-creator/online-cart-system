package model;

/**
 * Represents an electronic product.
 * Demonstrates INHERITANCE (extends Product) and POLYMORPHISM (overrides methods).
 */
public class Electronics extends Product {

    private String brand;
    private int warrantyMonths;
    private static final double ELECTRONICS_DISCOUNT = 0.05; // 5% discount

    /**
     * Constructs an Electronics product.
     * @param productId      unique ID
     * @param name           product name
     * @param price          price
     * @param stock          available stock
     * @param brand          manufacturer brand
     * @param warrantyMonths warranty period in months
     */
    public Electronics(String productId, String name, double price, int stock,
                       String brand, int warrantyMonths) {
        super(productId, name, price, stock, "Electronics");
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
    }

    /** @return the brand name */
    public String getBrand() { return brand; }

    /** @return warranty in months */
    public int getWarrantyMonths() { return warrantyMonths; }

    /**
     * Electronics get a flat 5% discount.
     * POLYMORPHISM: overrides abstract method from Product.
     * @return discounted price
     */
    @Override
    public double getDiscountedPrice() {
        return getPrice() * (1 - ELECTRONICS_DISCOUNT);
    }

    /**
     * POLYMORPHISM: overrides abstract method from Product.
     * @return formatted product description
     */
    @Override
    public String getDescription() {
        return String.format(
            "Electronics | %s by %s | PHP %.2f (5%% off: PHP %.2f) | Warranty: %d months",
            getName(), brand, getPrice(), getDiscountedPrice(), warrantyMonths
        );
    }

    @Override
    public String toString() {
        return super.toString() + " [Electronics | " + brand + " | " + warrantyMonths + " mo. warranty]";
    }
}
