package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user's shopping cart.
 * Demonstrates AGGREGATION: ShoppingCart contains CartItems.
 * Also implements Discountable interface (ABSTRACTION).
 */
public class ShoppingCart implements Discountable {

    private User owner;                     // Association: cart belongs to a User
    private List<CartItem> items;           // Aggregation: cart holds CartItems
    private String promoCode;

    // Supported promo codes
    private static final double MAX_DISCOUNT = 0.30;

    /**
     * Constructs a ShoppingCart for the given user.
     * @param owner the user who owns this cart
     */
    public ShoppingCart(User owner) {
        this.owner = owner;
        this.items = new ArrayList<>();
        this.promoCode = "";
    }

    /** @return the cart owner */
    public User getOwner() { return owner; }

    /** @return a copy of the item list */
    public List<CartItem> getItems() { return new ArrayList<>(items); }

    /** @return number of distinct items */
    public int getItemCount() { return items.size(); }

    /**
     * Adds a product to the cart. If already present, increases quantity.
     * Validates that sufficient stock exists.
     * @param product  product to add
     * @param quantity amount to add
     */
    public void addProduct(Product product, int quantity) {
        if (!product.isAvailable()) {
            System.out.println("[Cart] " + product.getName() + " is out of stock.");
            return;
        }
        if (quantity > product.getStock()) {
            System.out.println("[Cart] Only " + product.getStock() + " units available for " + product.getName());
            return;
        }

        // Check if already in cart
        for (CartItem item : items) {
            if (item.getProduct().getProductId().equals(product.getProductId())) {
                int newQty = item.getQuantity() + quantity;
                if (newQty > product.getStock()) {
                    System.out.println("[Cart] Cannot add more — stock limit reached for " + product.getName());
                    return;
                }
                item.setQuantity(newQty);
                System.out.println("[Cart] Updated quantity of " + product.getName() + " to " + newQty);
                return;
            }
        }

        items.add(new CartItem(product, quantity));
        System.out.println("[Cart] Added: " + product.getName() + " x" + quantity);
    }

    /**
     * Removes a product from the cart by product ID.
     * @param productId the product to remove
     * @return true if removed successfully
     */
    public boolean removeProduct(String productId) {
        return items.removeIf(item -> item.getProduct().getProductId().equals(productId));
    }

    /**
     * Updates the quantity of an existing item.
     * @param productId ID of the product
     * @param quantity  new quantity
     */
    public void updateQuantity(String productId, int quantity) {
        for (CartItem item : items) {
            if (item.getProduct().getProductId().equals(productId)) {
                if (quantity <= 0) {
                    removeProduct(productId);
                    return;
                }
                item.setQuantity(quantity);
                return;
            }
        }
        System.out.println("[Cart] Product not found in cart: " + productId);
    }

    /** Clears all items from the cart. */
    public void clearCart() {
        items.clear();
        promoCode = "";
    }

    /**
     * Returns total price without any discounts.
     * @return raw total
     */
    public double getTotalPrice() {
        return items.stream().mapToDouble(CartItem::getSubtotal).sum();
    }

    /**
     * Returns total after product discounts (but before promo code).
     * POLYMORPHISM in action: calls getDiscountedPrice() on each Product subtype.
     * @return discounted subtotal
     */
    public double getDiscountedTotal() {
        return items.stream().mapToDouble(CartItem::getDiscountedSubtotal).sum();
    }

    /**
     * Sets the promo code to be applied at checkout.
     * @param code the promo code
     */
    public void setPromoCode(String code) {
        this.promoCode = (code != null) ? code.toUpperCase().trim() : "";
    }

    /**
     * Implements Discountable interface.
     * Applies a promo code discount on top of the discounted total.
     * @param code the promo code
     * @return final price after promo code
     */
    @Override
    public double applyPromoCode(String code) {
        double base = getDiscountedTotal();
        double promoDiscount = switch (code.toUpperCase()) {
            case "SAVE10" -> 0.10;
            case "WELCOME20" -> 0.20;
            case "FLASH30" -> 0.30;
            default -> 0.0;
        };
        return base * (1 - promoDiscount);
    }

    /**
     * Implements Discountable interface.
     * @return maximum allowed discount (30%)
     */
    @Override
    public double getMaxDiscount() { return MAX_DISCOUNT; }

    /**
     * Computes the final payable amount including promo code.
     * @return final total
     */
    public double getFinalTotal() {
        if (promoCode.isEmpty()) return getDiscountedTotal();
        return applyPromoCode(promoCode);
    }

    /** @return the currently active promo code */
    public String getPromoCode() { return promoCode; }

    /**
     * Prints the cart contents in a formatted receipt style.
     */
    public void printCart() {
        if (items.isEmpty()) {
            System.out.println("[Cart] Your cart is empty.");
            return;
        }
        System.out.println("========================================");
        System.out.println("   CART — " + owner.getUsername());
        System.out.println("========================================");
        for (CartItem item : items) {
            System.out.println("  " + item);
        }
        System.out.println("----------------------------------------");
        System.out.printf("  Original Total:    PHP %10.2f%n", getTotalPrice());
        System.out.printf("  After Discounts:   PHP %10.2f%n", getDiscountedTotal());
        if (!promoCode.isEmpty()) {
            System.out.printf("  Promo Code (%s): -PHP %10.2f%n", promoCode, getDiscountedTotal() - getFinalTotal());
        }
        System.out.printf("  TOTAL DUE:         PHP %10.2f%n", getFinalTotal());
        System.out.println("========================================");
    }
}
