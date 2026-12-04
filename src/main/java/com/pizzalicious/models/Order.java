package com.pizzalicious.models;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Manages a customer's order, including items, validation, and total calculation.
 */
public class Order {
    // use interface to reference collection to allow all items that implement
    private final List<OrderItem> items = new ArrayList<>();

    // experiment with LinkedHashMap
    private final Map<OrderItem, Integer> itemQuantities = new LinkedHashMap<>();

    // add new items through specific manager method
    public void addItem(OrderItem item) {
        addItem(item, 1); // adds quantity 1
    }

    // overloaded method to handle quantity increment
    public void addItem(OrderItem item, int quantity) {
        if (quantity > 0) {
            itemQuantities.merge(item, quantity, Integer::sum);
        }
    }

    // getter using defensive copy approach
    public List<OrderItem> getItems() {
        return new ArrayList<>(this.items); // return new list wrapping original elements
    }

    // hashmap usage
    public Map<OrderItem, Integer> getItemQuantities() {
        return new LinkedHashMap<>(itemQuantities);
    }

    public void displayItemsNewestFirst() {
        // early return for first edge case: empty order
        if (itemQuantities.isEmpty()) {
            System.out.println("  (No items in order yet)");
            return;
        }

        // table with headers
        System.out.printf("  %-4s %-45s %10s%n", "Qty", "Item", "Subtotal");
        System.out.println("  " + "-".repeat(62));

        getEntriesNewestFirst()
                .map(entry -> {
                    OrderItem item = entry.getKey();
                    int qty = entry.getValue();

                    // Extracts only the first line of the description to prevent multi-line
                    // text from breaking the strict receipt column alignments.
                    String firstLine = item.getDescription().split("\\R")[0];

                    return String.format("  %-4d %-45s $%9.2f", qty, firstLine, item.getPrice() * qty);
                })
                .forEach(System.out::println);

    }

    // Calculate total by summing each item's getPrice()
    public double calculateTotal() {
        return itemQuantities.entrySet().stream()
                // price multiplied by quantity value
                .mapToDouble(entry -> entry.getKey().getPrice() * entry.getValue())
                .sum();
    }

    // Consider an order valid if it has at least one pizza,
    // or if it has no pizzas but includes a drink or garlic knots
    public boolean isValidForCheckout() {
        // handle an empty order as invalid
        if (itemQuantities.isEmpty()) {
            return false;
        }

        // anyMatch() triggers short-circuit behavior
        boolean hasPizza = itemQuantities.keySet().stream()
                .anyMatch(item -> item instanceof Pizza);
        boolean hasDrinkOrKnots = itemQuantities.keySet().stream()
                .anyMatch(item -> item instanceof Drink || item instanceof GarlicKnots);

        return hasPizza || hasDrinkOrKnots;
    }

    // stream helper
    private Stream<Map.Entry<OrderItem, Integer>> getEntriesNewestFirst() {
        List<Map.Entry<OrderItem, Integer>> entries = new ArrayList<>(itemQuantities.entrySet());
        return IntStream.range(0, entries.size())
                .mapToObj(i -> entries.get(entries.size() - 1 - i));
    }

    // receipt formatter for an order so that checkout and saved receipts show consistent order details and totals
    public String getReceiptText() {
        String header = """
                ==============================================================
                                    PIZZA-licious Receipt
                ==============================================================
                %-4s %-45s %10s
                %s
                """.formatted("Qty", "Item", "Subtotal", "-".repeat(62));

        String body = getEntriesNewestFirst()
                .map(entry -> {
                    OrderItem item = entry.getKey();
                    int qty = entry.getValue();
                    double subtotal = item.getPrice() * qty;
                    return String.format("%-4d %s%n%51s $%9.2f%n%s%n",
                            qty, item.getDescription(), "Line Subtotal:", subtotal, "-".repeat(62));
                })
                .collect(Collectors.joining());

        String footer = String.format("%51s $%9.2f%n==============================================================%n",
                "TOTAL:", calculateTotal());

        return header + body + footer;
    }
}
