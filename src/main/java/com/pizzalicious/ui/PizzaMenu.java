package com.pizzalicious.ui;

import com.pizzalicious.models.Pizza;
import com.pizzalicious.models.Pizza.ToppingCategory;
import com.pizzalicious.models.Pizza.CrustType;
import com.pizzalicious.models.Pizza.PizzaSize;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Interactive console wizard for building a custom Pizza.
 */
public class PizzaMenu {
    /**
     * DESIGN NOTE: Representing as a List rather than an Enum to allow menu items
     * to potentially represent dynamic store data rather than permanent code logic.
     * Enums are for fixed structural properties that drive backend calculation rules.
     * —like Size or CrustType—
     * Hardcoding the actual pizza flavors into an Enum would mean having to
     * stop, modify, and recompile to change a price or add a seasonal item.
     * Using a List allows the program to dynamically swap, update,
     * or load entirely new pizza options at runtime (i.e. from an external text file)
     * without breaking encapsulation.
     */

    private static final List<String> SAUCES = List.of(
            "Marinara", "Alfredo", "Pesto", "BBQ", "Buffalo", "Olive Oil"
    );
    private static final List<String> SIDES = List.of(
            "Red Pepper", "Parmesan"
    );

    public static Pizza buildPizza(Scanner read) {
        System.out.println("\n--- Add Pizza ---");

        Pizza.PizzaSize size = selectSize(read);
        Pizza.CrustType crust = selectCrust(read);

        System.out.print("Would you like stuffed crust? (y/n): ");
        boolean stuffedCrust = read.nextLine().trim().equalsIgnoreCase("y");

        Pizza pizza = new Pizza(size, crust, stuffedCrust);

        selectToppingsByCategory(read, pizza, ToppingCategory.MEAT, "Meats");
        selectToppingsByCategory(read, pizza, ToppingCategory.CHEESE, "Cheeses");
        selectToppingsByCategory(read, pizza, ToppingCategory.REGULAR, "Regular Toppings");

        // Updating sauces
        List<String> chosenSauces = selectListOptions(read, SAUCES, "Sauces");
        chosenSauces.forEach(pizza::addSauce);

        // Updating sides
        List<String> chosenSides = selectListOptions(read, SIDES, "Sides");
        chosenSides.forEach(pizza::addSide);

        System.out.println("Pizza added to order!");
        return pizza;
    }

    private static PizzaSize selectSize(Scanner read) {return PizzaSize.MEDIUM;}
    private static CrustType selectCrust(Scanner read) {return CrustType.REGULAR;}
    private static void selectToppingsByCategory(Scanner read, Pizza pizza, ToppingCategory category, String title) {}

    // input validation method
    private static List<String> selectListOptions(Scanner read, List<String> options, String title) {
        // Create a local list to hold the user's selections
        List<String> selections = new ArrayList<>();
        boolean adding = true;

        while (adding) {
            System.out.println("\nSelect " + title + " (0 to finish):");
            for (int i = 0; i < options.size(); i++) {
                System.out.printf("%d) %s%n", i + 1, options.get(i));
            }
            System.out.print("Choice: ");
            String input = read.nextLine().trim();

            if ("0".equals(input)) {
                adding = false;
            } else {
                // provide default invalid unless validated
                int idx = parseChoice(input, options.size(), -1);
                if (idx >= 0) {
                    String chosen = options.get(idx);

                    // add the choice to local list
                    selections.add(chosen);
                    System.out.println("Added " + chosen);
                } else {
                    System.out.println("Invalid choice.");
                }
            }
        }

        // Return the collected choices back to the caller
        return selections;
    }

    // input validation helper method
    private static int parseChoice(String input, int max, int defaultIndex) {
        try {
            // Trim spaces, convert string to an integer, and adjust index
            int val = Integer.parseInt(input.trim()) - 1;

            // Verify the calculated index actually exists in the list.
            // It must be at least 0 and strictly less than the list's total size (max).
            if (val >= 0 && val < max) {
                return val; // Success: Return the valid list index
            }
        } catch (NumberFormatException ignored) {
            // If the user typed text instead of numbers, Integer.parseInt throws an exception.
        }

        // If the input was text, out of bounds, or negative, skip everything and return the safe default.
        return defaultIndex;
    }
}
