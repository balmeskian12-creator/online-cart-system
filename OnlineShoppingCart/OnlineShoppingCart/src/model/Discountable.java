package model;

/**
 * Interface defining the contract for discountable items.
 * Demonstrates ABSTRACTION using interfaces.
 * Multiple classes can implement this differently (POLYMORPHISM).
 */
public interface Discountable {

    /**
     * Applies a promotional discount code.
     * @param code the promo code string
     * @return the final discounted price after applying the promo code
     */
    double applyPromoCode(String code);

    /**
     * Returns the maximum allowed discount percentage for this item.
     * @return discount cap as a decimal (e.g., 0.30 for 30%)
     */
    double getMaxDiscount();
}
