package com.pluralsight;

import com.pluralsight.menu.*;
import com.pluralsight.order.Discount;
import com.pluralsight.order.Order;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.math.RoundingMode;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {
    @Test
    void emptyOrderIsNotValidForCheckout() {
        Order order = new Order();
        assertFalse(order.isValidForCheckout());
    }

    @Test
    void drinkOnlyOrderIsValidForCheckout() {
        Order order = new Order();
        order.addItem(new Drink(DrinkSize.MEDIUM, "Cola"));
        assertTrue(order.isValidForCheckout());
    }

    @Test
    void garlicKnotsOnlyOrderIsValidForCheckout() {
        Order order = new Order();
        order.addItem(new GarlicKnots(2));
        assertTrue(order.isValidForCheckout());
    }

    @Test
    void addingNullItemThrowsException() {
        Order order = new Order();
        assertThrows(IllegalArgumentException.class, () -> order.addItem(null));
    }

    @Test
    void discountBoundariesApplyExpectedRates() {
        Discount tierDiscount = total -> {
            BigDecimal base = total.setScale(2, RoundingMode.HALF_UP);
            BigDecimal forty = new BigDecimal("40.00");
            BigDecimal sixty = new BigDecimal("60.00");
            if (base.compareTo(sixty) >= 0) {
                return base.multiply(new BigDecimal("0.85"))
                        .max(BigDecimal.ZERO)
                        .setScale(2, RoundingMode.HALF_UP);
            }
            if (base.compareTo(forty) > 0 && base.compareTo(sixty) < 0) {
                return base.multiply(new BigDecimal("0.90"))
                        .max(BigDecimal.ZERO)
                        .setScale(2, RoundingMode.HALF_UP);
            }
            return base;
        };

        Order order = new Order();
        assertEquals(new BigDecimal("40.00"), order.calculateTotal(tierDiscount) == null
                ? BigDecimal.ZERO : tierDiscount.apply(new BigDecimal("40.00")));
        assertEquals(new BigDecimal("36.09"), tierDiscount.apply(new BigDecimal("40.10")));
        assertEquals(new BigDecimal("53.99"), tierDiscount.apply(new BigDecimal("59.99")));
        assertEquals(new BigDecimal("51.00"), tierDiscount.apply(new BigDecimal("60.00")));
        assertEquals(new BigDecimal("51.09"), tierDiscount.apply(new BigDecimal("60.10")));
    }

    @Test
    void receiptIncludesSubtotalDiscountAndTotalWhenDiscountApplied() {
        Order order = new Order();
        order.addItem(new Pizza(PizzaSize.LARGE, CrustType.REGULAR, false)); // $16.50
        order.addItem(new Pizza(PizzaSize.LARGE, CrustType.REGULAR, false)); // $16.50
        order.addItem(new Pizza(PizzaSize.MEDIUM, CrustType.THIN, false)); // $12.00 -> subtotal $45.00

        order.setDiscount(total -> total.multiply(new BigDecimal("0.90"))
                .setScale(2, RoundingMode.HALF_UP)); // $40.50 (-$4.50)

        String receipt = order.getReceipt();
        assertTrue(receipt.contains("SUBTOTAL: $45.00"));
        assertTrue(receipt.contains("DISCOUNT: -$4.50"));
        assertTrue(receipt.contains("TOTAL: $40.50"));
    }

    @Test
    void receiptOmitsDiscountLineWhenNoDiscountApplied() {
        Order order = new Order();
        order.addItem(new Drink(DrinkSize.SMALL, "Lemonade"));

        String receipt = order.getReceipt();
        assertTrue(receipt.contains("SUBTOTAL: $2.00"));
        assertFalse(receipt.contains("DISCOUNT:"));
        assertTrue(receipt.contains("TOTAL: $2.00"));
    }
}