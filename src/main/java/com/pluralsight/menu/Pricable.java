package com.pluralsight.menu;
import java.math.BigDecimal;
public interface Pricable {
    /**
     * Calculates item price.
     *
     * @return Item price.
     */
    BigDecimal getPrice();
}
