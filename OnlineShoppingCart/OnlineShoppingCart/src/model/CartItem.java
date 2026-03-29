package model;

/**
 * Represents a single item inside a shopping cart.
 * Demonstrates COMPOSITION: a CartItem HAS-A Product.
 * ASSOCIATION: CartItem is associated with User via ShoppingCart.
 */
public class CartItem {

    private Product product;  // Composition: CartItem contains a Product
    private int quantity;

    /**
     * Constructs a CartItem.
     * @param product  the product being added
     * @param quantity how many units
     */
    public CartItem(Product product, int quantity) {
        if (product == null) throw new IllegalArgumentException("Product cannot be null.");
        setQuantity(quantity);
        this.product = product;
    }

    /** @return the product */
    public Product getProduct() { return product; }

    /** @return the quantity */
    public int getQuantity() { return quantity; }

    /**
     * Sets the quantity of this cart item.
     * @param quantity must be >= 1
     */
    public void setQuantity(int quantity) {
        if (quantity < 1) throw new IllegalArgumentException("Quantity must be at least 1.");
        this.quantity = quantity;
    }

    /**
     * Returns the subtotal for this item (using regular price).
     * @return price * quantity
     */
    public double getSubtotal() {
        return product.getPrice() * quantity;
    }

    /**
     * Returns the discounted subtotal for this item.
     * @return discounted price * quantity
     */
    public double getDiscountedSubtotal() {
        return product.getDiscountedPrice() * quantity;
    }

    @Override
    public String toString() {
        return String.format("%-30s x%d  PHP %8.2f  (discounted: PHP %8.2f)",
            product.getName(), quantity, getSubtotal(), getDiscountedSubtotal());
    }
}
