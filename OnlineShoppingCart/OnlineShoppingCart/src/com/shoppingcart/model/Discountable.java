package com.shoppingcart.model;

/**
 * Interface defining a discount contract for products or orders.
 * Demonstrates Abstraction — any implementing class must define applyDiscount().
 *
 * @author OOP Final Project Group
 * @version 1.0
 */
public interface Discountable {

    /**
     * Applies a discount percentage to a given price.
     *
     * @param originalPrice the original price before discount
     * @param discountPct   the discount percentage (0.0 to 100.0)
     * @return discounted price
     */
    double applyDiscount(double originalPrice, double discountPct);

    /**
     * Returns the discount label or name for this discount type.
     *
     * @return discount label string
     */
    String getDiscountLabel();
}
