package com.pluralsight.menu;

import java.math.BigDecimal;
import java.util.Objects;

public class Drink extends MenuItem {
    private final DrinkSize size;
    private final String flavor;

    /**
     * Creates a drink with a size and flavor.
     *
     * @param size The drink size.
     * @param flavor The drink flavor.
     */
    public Drink(DrinkSize size, String flavor) {
        super("Drink");
        this.size = Objects.requireNonNull(size, "Drink size cannot be null.");
        Objects.requireNonNull(flavor, "Drink flavor cannot be null.");
        if (flavor.isBlank()) {
            throw new IllegalArgumentException("Drink flavor cannot be blank.");
        }
        this.flavor = flavor.trim();
    }
    /**
     * Gets the drink price.
     *
     * @return The drink price.
     */
    @Override
    public BigDecimal getPrice() {
        return size != null ? size.getPrice() : BigDecimal.ZERO;
    }

    /**
     * Gets the drink size.
     *
     * @return The drink size.
     */
    public DrinkSize getSize() {
        return size;
    }

    /**
     * Gets the drink flavor.
     *
     * @return The drink flavor.
     */
    public String getFlavor() {
        return flavor;
    }
    @Override
    public String getDescription() {
        return size + " " + flavor + " Drink";
    }
}
