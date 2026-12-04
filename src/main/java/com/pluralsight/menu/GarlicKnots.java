package com.pluralsight.menu;

import java.math.BigDecimal;

public class GarlicKnots extends MenuItem {
    private static final BigDecimal UNIT_PRICE = new BigDecimal("1.50");
    private final int quantity;

    /**
     * Creates an order of garlic knots.
     *
     * @param quantity Number of garlic knot orders.
     */
    public GarlicKnots(int quantity) {
        super("Garlic Knots");
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }
        this.quantity = quantity;
    }

    /**
     * Gets the total garlic knot price.
     *
     * @return The garlic knot price.
     */
    public BigDecimal getPrice() {
        return UNIT_PRICE.multiply(BigDecimal.valueOf(quantity));
    }

    /**
     * Gets the quantity ordered.
     *
     * @return The quantity ordered.
     */
    public int getQuantity() {
        return quantity;
    }
    @Override
    public String getDescription() {
        return quantity + "x Garlic Knots";
    }
}
