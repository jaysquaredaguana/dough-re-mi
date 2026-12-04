package com.pizzalicious.models;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Represents a customizable pizza with PizzaSize, CrustType, stuffed crust option,
 * and categorized Topping enums.
 */
public class Pizza implements OrderItem {
    public enum PizzaSize {
        // constants
        PERSONAL(8.50, 1.00, 0.50, 0.75, 0.30, "8\" Personal"),
        MEDIUM(12.00, 2.00, 1.00, 1.50, 0.60, "12\" Medium"),
        LARGE(16.50, 3.00, 1.50, 2.25, 0.90, "16\" Large");
        // fields
        public final double basePrice;
        public final double meatPrice;
        public final double extraMeatPrice;
        public final double cheesePrice;
        public final double extraCheesePrice;
        public final String label;
        // constructor
        PizzaSize(double basePrice, double meatPrice, double extraMeatPrice,
                  double cheesePrice, double extraCheesePrice, String label) {
            this.basePrice = basePrice;
            this.meatPrice = meatPrice;
            this.extraMeatPrice = extraMeatPrice;
            this.cheesePrice = cheesePrice;
            this.extraCheesePrice = extraCheesePrice;
            this.label = label;
        }
    }

    public enum CrustType {
        THIN("Thin"),
        REGULAR("Regular"),
        THICK("Thick"),
        CAULIFLOWER("Cauliflower");

        public final String label;

        CrustType(String label) {
            this.label = label;
        }
    }

    public enum ToppingCategory {
        MEAT, CHEESE, REGULAR
    }

    public enum Topping {
        // Meats
        PEPPERONI("Pepperoni", ToppingCategory.MEAT),
        SAUSAGE("Sausage", ToppingCategory.MEAT),
        HAM("Ham", ToppingCategory.MEAT),
        BACON("Bacon", ToppingCategory.MEAT),
        CHICKEN("Chicken", ToppingCategory.MEAT),
        MEATBALL("Meatball", ToppingCategory.MEAT),

        // Cheeses
        MOZZARELLA("Mozzarella", ToppingCategory.CHEESE),
        PARMESAN("Parmesan", ToppingCategory.CHEESE),
        RICOTTA("Ricotta", ToppingCategory.CHEESE),
        GOAT_CHEESE("Goat Cheese", ToppingCategory.CHEESE),
        BUFFALO("Buffalo", ToppingCategory.CHEESE),

        // Regular Toppings
        ONIONS("Onions", ToppingCategory.REGULAR),
        MUSHROOMS("Mushrooms", ToppingCategory.REGULAR),
        BELL_PEPPERS("Bell Peppers", ToppingCategory.REGULAR),
        OLIVES("Olives", ToppingCategory.REGULAR),
        TOMATOES("Tomatoes", ToppingCategory.REGULAR),
        SPINACH("Spinach", ToppingCategory.REGULAR),
        BASIL("Basil", ToppingCategory.REGULAR),
        PINEAPPLE("Pineapple", ToppingCategory.REGULAR),
        ANCHOVIES("Anchovies", ToppingCategory.REGULAR);

        public final String label;
        public final ToppingCategory category;

        Topping(String label, ToppingCategory category) {
            this.label = label;
            this.category = category;
        }
    }

    // pizza properties
    private final PizzaSize size;
    private final CrustType crust;
    private final boolean stuffedCrust;
    private final Map<Topping, Integer> toppings = new LinkedHashMap<>();
    private final Map<Topping, Integer> extraToppings = new LinkedHashMap<>();
    private final Map<String, Integer> sauces = new LinkedHashMap<>();
    private final Map<String, Integer> sides = new LinkedHashMap<>();

    // constructor for base pizza
    public Pizza(PizzaSize size, CrustType crust, boolean stuffedCrust) {
        this.size = size;
        this.crust = crust;
        this.stuffedCrust = stuffedCrust;
    }

    // Topping enum categorized as regular and premium
    public void addTopping(Topping topping, boolean isExtra) {
        // each topping handled individually, keep price calculation separate
        toppings.merge(topping, 1, Integer::sum);
        // extra toppings have their own prices to be calculated
        if (isExtra) {
            extraToppings.merge(topping, 1, Integer::sum);
        }
    }

    public void addSauce(String sauce) {
        sauces.merge(sauce, 1, Integer::sum);
    }

    public void addSide(String side) {
        sides.merge(side, 1, Integer::sum);
    }

    @Override
    public double getPrice() {
        double toppingsTotal = toppings.entrySet().stream()
                .mapToDouble(e -> switch (e.getKey().category) {
                    case MEAT -> size.meatPrice * e.getValue();
                    case CHEESE -> size.cheesePrice * e.getValue();
                    case REGULAR -> 0.0;
                })
                .sum();

        double extraTotal = extraToppings.entrySet().stream()
                .mapToDouble(e -> switch (e.getKey().category) {
                    case MEAT -> size.extraMeatPrice * e.getValue();
                    case CHEESE -> size.extraCheesePrice * e.getValue();
                    case REGULAR -> 0.0;
                })
                .sum();

        return size.basePrice + toppingsTotal + extraTotal;
    }

    @Override
    public String getDescription() {
        return String.format(
                "%s Pizza (%s Crust%s) - $%.2f%n" +
                        "  Toppings: %s%n" +
                        "  Extra Toppings: %s%n" +
                        "  Sauces: %s%n" +
                        "  Sides: %s",
                size.label, crust.label, stuffedCrust ? ", Stuffed" : "", getPrice(),
                formatMap(toppings), formatMap(extraToppings), formatMap(sauces), formatMap(sides)
        );
    }

    private <K> String formatMap(Map<K, Integer> map) {
        if (map.isEmpty()) return "None";
        return map.entrySet().stream()
                .map(e -> e.getKey() + " x" + e.getValue())
                .collect(Collectors.joining(", "));
    }
}
