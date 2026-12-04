package com.pluralsight.menu;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.Objects;

public class Pizza extends MenuItem {
    private PizzaSize size;
    private CrustType crustType;
    private boolean stuffedCrust;
    private List<String> sides;

    private List<Topping> toppings;
    private List<Topping> extraToppings;
    private List<String> sauces;

    /**
     * Creates a pizza with the selected size, crust, and stuffed crust option.
     *
     * @param size The pizza size.
     * @param crustType The crust type.
     * @param stuffedCrust Whether the pizza has stuffed crust.
     */
    public Pizza(PizzaSize size, CrustType crustType, boolean stuffedCrust ) {

        super("Pizza");

        this.size = Objects.requireNonNull(size, "Pizza size cannot be null.");
        this.crustType = Objects.requireNonNull(crustType, "Crust type cannot be null.");
        this.stuffedCrust = stuffedCrust;


        // Initialize all lists so adding toppings, sauces, or sides never throws NullPointerException
        this.toppings = new ArrayList<>();
        this.extraToppings = new ArrayList<>();
        this.sauces = new ArrayList<>();
        this.sides = new ArrayList<>();
    }

    /**
     * Adds a topping to the pizza.
     *
     * @param topping The topping to add.
     */
    public void addTopping(Topping topping) {
        toppings.add(Objects.requireNonNull(topping, "Topping cannot be null."));
    }

    /**
     * Adds an extra topping to the pizza.
     *
     * @param topping The extra topping to add.
     */
    public void addExtraTopping(Topping topping) {
        extraToppings.add(Objects.requireNonNull(topping, "Topping cannot be null."));
    }

    /**
     * Adds a sauce to the pizza.
     *
     * @param sauce The sauce to add.
     */
    public void addSauce(String sauce) {
        sauces.add(validateNonBlankText(sauce, "Sauce"));
    }
    /**
     * Adds a side to the pizza.
     *
     * @param side The side to add.
     */
    public void addSide(String side) {
        sides.add(validateNonBlankText(side, "Side"));
    }

    private String validateNonBlankText(String value, String fieldName) {
        Objects.requireNonNull(value, fieldName + " cannot be null.");
        if (value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " cannot be blank.");
        }
        return value.trim();
    }

    /**
     * Calculates the pizza price.
     *
     * @return The pizza price.
     */
    public BigDecimal calculatePrice() {

        if (size == null) {
            return BigDecimal.ZERO;
        }
        BigDecimal price = size.getBasePrice();

        for (Topping topping : toppings) {
            if (topping == null) {
                continue;
            }
            if (topping.getCategory() == ToppingCategory.MEAT) {
                price = price.add(size.getMeatPrice());
            } else if (topping.getCategory() == ToppingCategory.CHEESE) {
                price = price.add(size.getCheesePrice());
            }
        }

        for (Topping extra : extraToppings) {
            if (extra == null) {
                continue;
            }
            if (extra.getCategory() == ToppingCategory.MEAT) {
                price = price.add(size.getExtraMeatPrice());
            } else if (extra.getCategory() == ToppingCategory.CHEESE) {
                price = price.add(size.getExtraCheesePrice());
            }
        }

        return price;
    }

    /**
     * Gets the pizza size.
     *
     * @return The pizza size.
     */
    public PizzaSize getSize() {
        return size;
    }

    /**
     * Gets the crust type.
     *
     * @return The crust type.
     */
    public CrustType getCrustType() {
        return crustType;
    }

    /**
     * Gets the stuffed crust status.
     *
     * @return True if stuffed crust was selected.
     */
    public boolean isStuffedCrust() {
        return stuffedCrust;
    }

    /**
     * Gets the toppings list.
     *
     * @return A list of toppings.
     */
    public List<Topping> getToppings() {
        return Collections.unmodifiableList(toppings);
    }

    /**
     * Gets the extra toppings list.
     *
     * @return A list of extra toppings.
     */
    public List<Topping> getExtraToppings() {
        return Collections.unmodifiableList(extraToppings);
    }

    /**
     * Gets the sauces list.
     *
     * @return A list of sauces.
     */
    public List<String> getSauces() {
        return Collections.unmodifiableList(sauces);
    }
    /**
     * Gets a side to the pizza.
     *
     * @return  side The side to add.
     */
    public List<String> getSides() {
        return Collections.unmodifiableList(sides);
    }

    @Override
    public BigDecimal getPrice() {
        return calculatePrice();
    }

    @Override
    public String getDescription() {

        StringBuilder description = new StringBuilder();

        description.append(size)
                .append(" Pizza - ")
                .append(crustType);

        if (stuffedCrust) {
            description.append(" - Stuffed Crust");
        }
        if (!toppings.isEmpty()) {
            description.append("\n   Toppings: ");
            for (int i = 0; i < toppings.size(); i++) {
                if (i > 0) {
                    description.append(", ");
                }
                description.append(toppings.get(i).getName());
            }
        }

        if (!extraToppings.isEmpty()) {
            description.append("\n   Extra Toppings: ");
            for (int i = 0; i < extraToppings.size(); i++) {
                if (i > 0) {
                    description.append(", ");
                }
                description.append(extraToppings.get(i).getName());
            }
        }

        if (!sauces.isEmpty()) {
            description.append("\n   Sauces: ")
                    .append(String.join(", ", sauces));
        }
        if (!sides.isEmpty()) {
            description.append("\n   Sides: ")
                    .append(String.join(", ", sides));
        }

        return description.toString();
    }
}
