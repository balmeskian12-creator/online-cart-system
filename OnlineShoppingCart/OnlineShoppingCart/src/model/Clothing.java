package model;

/**
 * Represents a clothing product.
 * Demonstrates INHERITANCE from Product and POLYMORPHISM via method overriding.
 */
public class Clothing extends Product {

    private String size;
    private String material;
    private static final double CLOTHING_DISCOUNT = 0.10; // 10% discount

    /**
     * Constructs a Clothing product.
     * @param productId unique ID
     * @param name      product name
     * @param price     price
     * @param stock     available stock
     * @param size      clothing size (S, M, L, XL, etc.)
     * @param material  fabric material
     */
    public Clothing(String productId, String name, double price, int stock,
                    String size, String material) {
        super(productId, name, price, stock, "Clothing");
        this.size = size;
        this.material = material;
    }

    /** @return the clothing size */
    public String getSize() { return size; }

    /** @return the material type */
    public String getMaterial() { return material; }

    /**
     * Clothing gets a 10% discount.
     * POLYMORPHISM: overrides abstract method from Product.
     * @return discounted price
     */
    @Override
    public double getDiscountedPrice() {
        return getPrice() * (1 - CLOTHING_DISCOUNT);
    }

    /**
     * POLYMORPHISM: overrides abstract method from Product.
     * @return formatted product description
     */
    @Override
    public String getDescription() {
        return String.format(
            "Clothing | %s | Size: %s | Material: %s | PHP %.2f (10%% off: PHP %.2f)",
            getName(), size, material, getPrice(), getDiscountedPrice()
        );
    }

    @Override
    public String toString() {
        return super.toString() + " [Clothing | Size: " + size + " | " + material + "]";
    }
}
