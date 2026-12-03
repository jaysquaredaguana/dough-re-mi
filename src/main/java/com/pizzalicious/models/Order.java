package com.pizzalicious.models;

import java.util.ArrayList;
import java.util.List;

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
}
