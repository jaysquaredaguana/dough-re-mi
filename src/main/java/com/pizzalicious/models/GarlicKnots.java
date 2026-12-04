package com.pizzalicious.models;

import java.util.Objects;

/**
 * Represents an order of Garlic Knots.
 */
public class GarlicKnots implements OrderItem {
    private static final double PRICE = 1.50;

    @Override
    public double getPrice() {
        return PRICE;
    }

    @Override
    public String getDescription() {
        return String.format("Garlic Knots - $%.2f", PRICE);
    }

    // override methods for LinkedHashMap

    @Override
    public boolean equals(Object o) {
        return this == o || (o != null && getClass() == o.getClass());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), PRICE);
    }
}
