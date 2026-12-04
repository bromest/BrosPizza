package com.pluralsight.menu;

import java.math.BigDecimal;

public enum PizzaSize {
    SMALL("8\"", new BigDecimal("8.50")),
    MEDIUM("12\"", new BigDecimal("12.00")),
    LARGE("16\"", new BigDecimal("16.50"));

    private final String label;
    private final BigDecimal basePrice;

    PizzaSize(String label, BigDecimal basePrice) {
        this.label = label;
        this.basePrice = basePrice;
    }

    public BigDecimal getBasePrice() {
        return basePrice;
    }

    public BigDecimal getMeatPrice() {
        return switch (this) {
            case SMALL -> new BigDecimal("1.00");
            case MEDIUM -> new BigDecimal("2.00");
            case LARGE -> new BigDecimal("3.00");
        };
    }

    public BigDecimal getExtraMeatPrice() {
        return switch (this) {
            case SMALL -> new BigDecimal("0.50");
            case MEDIUM -> new BigDecimal("1.00");
            case LARGE -> new BigDecimal("1.50");
        };
    }

    public BigDecimal getCheesePrice() {
        return switch (this) {
            case SMALL -> new BigDecimal("0.75");
            case MEDIUM -> new BigDecimal("1.50");
            case LARGE -> new BigDecimal("2.25");
        };
    }

    public BigDecimal getExtraCheesePrice() {
        return switch (this) {
            case SMALL -> new BigDecimal("0.30");
            case MEDIUM -> new BigDecimal("0.60");
            case LARGE -> new BigDecimal("0.90");
        };
    }

    @Override
    public String toString() {
        return label;
    }
}