package com.pluralsight.order;
import java.math.BigDecimal;
@FunctionalInterface
public interface Discount {
    /**
     * Applies a discount to an order total.
     *
     * @param total The original order total.
     * @return The discounted total.
     */
    BigDecimal apply(BigDecimal total);
}
