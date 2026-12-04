package com.pizzalicious.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Manages a customer's order, including items, validation, and total calculation.
 */
public class Order {
    // use interface to reference collection to allow all items that implement
    private final List<OrderItem> items = new ArrayList<>();

    // add new items through specific manager method
    public void addItem(OrderItem item) {
        items.add(item);
    }

    // getter using defensive copy approach
    public List<OrderItem> getItems() {
        return new ArrayList<>(this.items); // return new list wrapping original elements
    }

    public void displayItemsNewestFirst() {
        // early return for first edge case: empty order
        if (items.isEmpty()) {
            System.out.println("(No items in order yet)");
            return;
        }

        // Create a quick copy so we don't mutate the original private list
        List<OrderItem> reversedItems = new ArrayList<>(items);
        Collections.reverse(reversedItems);

        reversedItems.forEach(item -> System.out.println("- " + item.getDescription()));
    }

    // Calculate total by summing each item's getPrice()
    public double calculateTotal() {
        return items.stream()
                .mapToDouble(OrderItem::getPrice)
                .sum();
    }

    // Consider an order valid if it has at least one pizza,
    // or if it has no pizzas but includes a drink or garlic knots
    public boolean isValidForCheckout() {
        // handle an empty order as invalid
        if (items.isEmpty()) {return false;}

        // anyMatch() triggers short-circuit behavior
        boolean hasPizza = items.stream().anyMatch(item -> item instanceof Pizza);
        boolean hasDrinkOrKnots = items.stream()
                .anyMatch(item -> item instanceof Drink || item instanceof GarlicKnots);

        return hasPizza || hasDrinkOrKnots;
    }

    // receipt formatter for an order so that checkout and saved receipts show consistent order details and totals
    public String getReceiptText() {
        StringBuilder sb = new StringBuilder();
        // create header
        sb.append("=== DOUGH-RE-MI Receipt ===\n");

        // Create a temporary copy to reverse safely
        List<OrderItem> reversedItems = new ArrayList<>(items);
        Collections.reverse(reversedItems);

        String itemsText = reversedItems.stream()
                .map(OrderItem::getDescription)
                // join items with a newline and ensure a trailing newline
                .collect(Collectors.joining("\n", "", "\n"));

        // create the collected list of items
        sb.append(itemsText);
        // create price total footer with calculated total
        sb.append(String.format("TOTAL: $%.2f%n", calculateTotal()));

        return sb.toString();
    }

}
