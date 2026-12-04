package com.pluralsight.order;

import com.pluralsight.menu.Drink;
import com.pluralsight.menu.GarlicKnots;
import com.pluralsight.menu.MenuItem;
import com.pluralsight.menu.Pizza;

import java.util.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class Order {

    private List<MenuItem> items;
    private Discount discount = total -> total;
    /**
     * Creates a new order.
     */
    public Order() {
        items = new ArrayList<>();
    }

    /**
     * Adds an item to the order.
     *
     * @param item The item to add.
     */
    public void addItem(MenuItem item) {
        if (item == null) {
            throw new IllegalArgumentException("MenuItem cannot be null.");
        }
        items.add(item);
    }

    /**
     * Removes an item from the order.
     *
     * @param item The item to remove.
     * @return true if removed.
     */
    public boolean removeItem(MenuItem item) {
        return items.remove(item);
    }
    /**
     * Checks whether the order meets checkout requirements
     * (at least 1 pizza, or if 0 pizzas, at least 1 drink or garlic knots).
     *
     * @return true if the order can be checked out.
     */
    public boolean isValidForCheckout() {
        if (items.isEmpty()) {
            return false;
        }
        boolean hasPizza = false;
        boolean hasDrinkOrKnots = false;
        for (MenuItem item : items) {
            if (item instanceof Pizza) {
                hasPizza = true;
            } else if (item instanceof Drink || item instanceof GarlicKnots) {
                hasDrinkOrKnots = true;
            } else {
                return false;
            }
        }
        return hasPizza || hasDrinkOrKnots;
    }

    /**
     * Calculates the order total using streams.
     *
     * @return Total price.
     */
    public BigDecimal calculateTotal() {
        return items.stream()
                .map(item -> item.getPrice() != null ? item.getPrice() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

    }
    /**
     * Calculates the order total with an optional discount.
     *
     * @param discount The discount to apply, or null for no discount.
     * @return Final total price.
     */
    public BigDecimal calculateTotal(Discount discount) {
        BigDecimal total = calculateTotal().setScale(2, RoundingMode.HALF_UP);
        if (discount == null) {
            return total;
        }
        BigDecimal discounted = discount.apply(total);
        BigDecimal safeTotal = discounted != null ? discounted : total;
        return safeTotal.max(BigDecimal.ZERO).setScale(2, RoundingMode.HALF_UP);
    }
    /**
     * Sets the discount applied to this order.
     *
     * @param discount Discount lambda, or null for no discount.
     */
    public void setDiscount(Discount discount) {
        this.discount = discount != null ? discount : total -> total;
    }

    /**
     * Gets the discount applied to this order.
     *
     * @return Current discount lambda.
     */
    public Discount getDiscount() { // Suggested: expose current order discount
        return discount;
    }

    /**
     * Calculates the final total using the order's configured discount.
     *
     * @return Discounted total scaled to two decimal places.
     */
    public BigDecimal calculateDiscountedTotal() {
        return calculateTotal(discount);
    }

    /**
     * Sorts items alphabetically.
     */
    public void sortItems() {
        items.sort(
                Comparator.comparing(MenuItem::getItemName)
        );
    }

    /**
     * Gets all order items.
     *
     * @return List of items.
     */
    public List<MenuItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    /**
     * Creates a printable receipt.
     *
     * @return Receipt text.
     */
    public String getReceipt() {

        StringBuilder receipt = new StringBuilder();

        receipt.append("=================================\n");
        receipt.append("         Bro's Pizza\n");
        receipt.append("=================================\n\n");

        items.forEach(item ->{
                    BigDecimal itemPrice = item.getPrice() != null ? item.getPrice() : BigDecimal.ZERO;

                receipt.append(item.getDescription())
                        .append(" - $")
                        .append(itemPrice.setScale(2, RoundingMode.HALF_UP))
                        .append("\n");
        });

        BigDecimal subtotal = calculateTotal().setScale(2, RoundingMode.HALF_UP);
        BigDecimal finalTotal = calculateDiscountedTotal();
        BigDecimal discountAmount = subtotal.subtract(finalTotal)
                .max(BigDecimal.ZERO)
                .setScale(2, RoundingMode.HALF_UP);

        receipt.append("\n---------------------------------\n");
        receipt.append("SUBTOTAL: $").append(subtotal).append("\n");
        if (discountAmount.compareTo(BigDecimal.ZERO) > 0) {
            receipt.append("DISCOUNT: -$").append(discountAmount).append("\n");
        }
        receipt.append("TOTAL: $").append(finalTotal);
        receipt.append("\n=================================");

        return receipt.toString();

    }
}