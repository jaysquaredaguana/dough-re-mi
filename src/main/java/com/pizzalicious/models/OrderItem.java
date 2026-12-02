package com.pizzalicious.models;

/**
 * Represents any purchasable item that can be added to a customer's order.
 */
public interface OrderItem {
    double getPrice();
    String getDescription();
}
