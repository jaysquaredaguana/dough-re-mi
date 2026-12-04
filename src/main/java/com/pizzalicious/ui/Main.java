package com.pizzalicious.ui;

import com.pizzalicious.models.Drink;
import com.pizzalicious.models.GarlicKnots;
import com.pizzalicious.models.Order;
import com.pizzalicious.util.ReceiptManager;

import java.util.Scanner;

public class Main {
    private static final Scanner read = new Scanner(System.in);
    private static final ReceiptManager receiptManager = new ReceiptManager();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n=== DOUGH-RE-MI Order Terminal ===");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            System.out.print("Select an option: ");

            String choice = read.nextLine().trim();
            switch (choice) {
                case "1" -> startNewOrder();
                case "0" -> { // Continue running until the user chooses Exit option
                    System.out.println("Thank you for using DOUGH-RE-MI ordering service. Goodbye!");
                    running = false;
                }
                // Reject invalid input without crashing and continue looping home menu
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void startNewOrder() {
        Order order = new Order();
        boolean ordering = true;

        while (ordering) {
            System.out.println("\n--- Current Order (Newest First) ---");
            order.displayItemsNewestFirst(); // sorted order display call
            System.out.printf("Current Total: $%.2f%n", order.calculateTotal()); // dynamic running total header

            System.out.println("\nOrder Screen:");
            System.out.println("1) Add Pizza");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Garlic Knots");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.print("Select an option: ");

            String choice = read.nextLine().trim();
            switch (choice) {
                case "1" -> {
                    // TODO: Implement Add Pizza wizard in Step 8
                    System.out.println("Add Pizza selected (coming in next step).");
                }
                case "2" -> addDrink(order);
                case "3" -> addGarlicKnots(order);
                case "4" -> {
                    if (!order.isValidForCheckout()) { // required order validation
                        System.out.println("Order with 0 pizzas must include at least one drink or garlic knots.");
                    } else {
                        handleCheckout(order);
                        ordering = false; // conclude ordering stage and exit loop
                    }
                }
                case "0" -> { // Cancel the in-progress order and return to the home screen
                    System.out.println("Order canceled. Returning to Home Screen.");
                    ordering = false;
                }
                // Handle invalid input without crashing and continue loop
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void addDrink(Order order) {
        System.out.println("\n--- Add Drink ---");

        Drink.Size size = null;

        // Continuous loop until a valid size is selected
        while (size == null) {
            System.out.println("1) Small ($2.00)");
            System.out.println("2) Medium ($2.50)");
            System.out.println("3) Large ($3.00)");
            System.out.print("Select size: ");

            size = switch (read.nextLine().trim()) {
                case "1" -> Drink.Size.SMALL;
                case "2" -> Drink.Size.MEDIUM;
                case "3" -> Drink.Size.LARGE;
                default -> {
                    System.out.println("\n[Error] Invalid size selection. Please pick 1, 2, or 3.\n");
                    yield null; // Keeps the loop going by leaving size as null
                }
            };
        }

        System.out.print("Enter drink flavor (e.g., Cola, Sprite, Lemonade): ");
        String flavor = read.nextLine().trim();
        if (flavor.isEmpty()) { // handle empty choice with a default assignment
            flavor = "Cola";
        }

        // Create and add the correctly sized Drink to the order
        order.addItem(new Drink(size, flavor));
        System.out.println("Drink added to order!");
    }

    // Create and add GarlicKnots to the current order
    private static void addGarlicKnots(Order order) {
        order.addItem(new GarlicKnots());
        System.out.println("Garlic Knots ($1.50) added to order!");
    }

    private static void handleCheckout(Order order) {
        System.out.println("\n=== Checkout ===");
        // Method handles display of all order details, every pizza with all toppings, and the total
        System.out.println(order.getReceiptText());

        // Continuous loop until a valid choice (1 or 2) is entered
        while (true) { // Offer confirmation and cancellation
            System.out.println("1) Confirm");
            System.out.println("2) Cancel");
            System.out.print("Select an option: ");

            String choice = read.nextLine().trim();

            if ("1".equals(choice)) { // On confirmation of a valid order, save a receipt
                receiptManager.saveReceipt(order);
                System.out.println("Order confirmed! Returning to Home Screen.");
                break; // Exit the loop and return
            } else if ("2".equals(choice)) {
                System.out.println("Order cancelled. Returning to Home Screen.");
                break; // Exit the loop and return
            } else {
                // Clearly enforce instructions to provide loop exit
                System.out.println("\n[Error] Invalid option. Please enter 1 to Confirm or 2 to Cancel.\n");
            }
        }
    }
}
