package com.pluralsight.menu;

import java.util.Objects;

public class Topping {
    private final String name;
    private final ToppingCategory category;

    /**
     * Creates a topping.
     *
     * @param name Topping name.
     * @param category Topping category.
     */
    public Topping(String name, ToppingCategory category) {
        Objects.requireNonNull(name, "Topping name cannot be null.");
        if (name.isBlank()) {
            throw new IllegalArgumentException("Topping name cannot be blank.");
        }
        this.name = name.trim();
        this.category = Objects.requireNonNull(category, "Topping category cannot be null.");
    }

    /**
     * Gets the topping name.
     *
     * @return Topping name.
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the topping category.
     *
     * @return Topping category.
     */
    public ToppingCategory getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return name;
    }
}
