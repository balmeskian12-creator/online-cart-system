package model;

/**
 * Abstract base class representing a product in the online shopping cart.
 * Demonstrates ABSTRACTION and ENCAPSULATION principles.
 * All product fields are private, accessed via getters/setters.
 */
public abstract class Product {

    // Encapsulated fields - private access only
    private String productId;
    private String name;
    private double price;
    private int stock;
    private String category;

    /**
     * Constructs a Product with all required fields.
     * @param productId unique identifier
     * @param name      product name
     * @param price     product price (must be > 0)
     * @param stock     available stock (must be >= 0)
     * @param category  product category
     */
    public Product(String productId, String name, double price, int stock, String category) {
        this.productId = productId;
        setName(name);
        setPrice(price);
        setStock(stock);
        this.category = category;
    }

    // ===================== Getters =====================

    /** @return the product ID */
    public String getProductId() { return productId; }

    /** @return the product name */
    public String getName() { return name; }

    /** @return the product price */
    public double getPrice() { return price; }

    /** @return available stock */
    public int getStock() { return stock; }

    /** @return product category */
    public String getCategory() { return category; }

    // ===================== Setters with Validation =====================

    /**
     * Sets the product name.
     * @param name must not be null or empty
     */
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be empty.");
        }
        this.name = name.trim();
    }

    /**
     * Sets the product price.
     * @param price must be greater than 0
     */
    public void setPrice(double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be greater than zero.");
        }
        this.price = price;
    }

    /**
     * Sets the stock count.
     * @param stock must be >= 0
     */
    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("Stock cannot be negative.");
        }
        this.stock = stock;
    }

    /** @return true if the product is in stock */
    public boolean isAvailable() {
        return stock > 0;
    }

    /**
     * Abstract method: each subclass defines how its discount is calculated.
     * Demonstrates ABSTRACTION - contract defined, implementation deferred.
     * @return discounted price
     */
    public abstract double getDiscountedPrice();

    /**
     * Abstract method: returns a formatted description of the product.
     * @return product description string
     */
    public abstract String getDescription();

    @Override
    public String toString() {
        return String.format("[%s] %s - PHP %.2f (Stock: %d)", productId, name, price, stock);
    }
}
