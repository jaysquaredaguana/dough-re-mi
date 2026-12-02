package com.pizzalicious.models;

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
}
