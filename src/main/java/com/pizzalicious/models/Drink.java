package com.pizzalicious.models;

/**
 * Represents a drink order with size-based pricing and flavor.
 */
public class Drink implements OrderItem {
    // PUBLIC ENUM: Anyone can see and use these states
    public enum DrinkSize {
        SMALL(2.00, "Small"),
        MEDIUM(2.50, "Medium"),
        LARGE(3.00, "Large");

        // public so code outside the class can read data directly from returned state
        // still immutable
        public final double price;
        public final String label;

        DrinkSize(double price, String label) {
            this.price = price;
            this.label = label;
        }
    }

    // PRIVATE INSTANCE VARIABLE: Only this class can change its actual state
    private final DrinkSize size;
    private final String flavor;

    public Drink(DrinkSize size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    @Override
    public double getPrice() {
        return size.price;
    }

    @Override
    public String getDescription() {
        return String.format("%s %s Drink - $%.2f", size.label, flavor, getPrice());
    }
}
