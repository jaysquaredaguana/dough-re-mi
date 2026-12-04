package com.pizzalicious.ui;

import com.pizzalicious.models.Pizza;
import com.pizzalicious.models.Pizza.Topping;
import com.pizzalicious.models.Pizza.ToppingCategory;
import com.pizzalicious.models.Pizza.CrustType;
import com.pizzalicious.models.Pizza.PizzaSize;
import com.pizzalicious.models.SignaturePizzas;

import java.util.ArrayList;
import java.util.Arrays;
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
        System.out.println("Select Pizza Type:");
        System.out.println("1) Custom Pizza");
        System.out.println("2) Margherita (Signature - 12\" Medium)");
        System.out.println("3) Veggie (Signature - 8\" Personal)");
        System.out.print("Choice: ");

        Pizza pizza;
        String typeChoice = read.nextLine().trim();
        if ("2".equals(typeChoice)) {
            pizza = SignaturePizzas.margherita();
            System.out.println("Starting with Signature Margherita. You may customize it further:");
        } else if ("3".equals(typeChoice)) {
            pizza = SignaturePizzas.veggie();
            System.out.println("Starting with Signature Veggie. You may customize it further:");
        } else {
            PizzaSize size = selectSize(read);
            CrustType crust = selectCrust(read);

            System.out.print("Would you like stuffed crust? (y/n): ");
            boolean stuffedCrust = read.nextLine().trim().equalsIgnoreCase("y");

            pizza = new Pizza(size, crust, stuffedCrust);
        }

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

    private static PizzaSize selectSize(Scanner read) {
        System.out.println("Select Pizza Size:");
        PizzaSize[] sizes = PizzaSize.values(); // array made from enum

        // display size options
        for (int i = 0; i < sizes.length; i++) {
            System.out.printf("%d) %s ($%.2f)%n", i + 1, sizes[i].label, sizes[i].basePrice);
        }

        System.out.print("Choice: ");
        int index = parseChoice(read.nextLine(), sizes.length, 1); // input validation
        return sizes[index];
    }

    private static CrustType selectCrust(Scanner read) {
        System.out.println("Select Crust Type:");
        CrustType[] crusts = CrustType.values();

        // display crust options
        for (int i = 0; i < crusts.length; i++) {
            System.out.printf("%d) %s%n", i + 1, crusts[i].label);
        }

        System.out.print("Choice: ");
        int index = parseChoice(read.nextLine(), crusts.length, 1);
        return crusts[index];
    }

    private static void selectToppingsByCategory(Scanner read, Pizza pizza, ToppingCategory category, String title) {
        // able to stream arrays into list interface
        List<Topping> options = Arrays.stream(Topping.values())
                .filter(t -> t.category == category)
                .toList();

        boolean adding = true;
        while (adding) {
            System.out.println("\nSelect " + title + " (0 to finish):");

            // display category options
            for (int i = 0; i < options.size(); i++) {
                System.out.printf("%d) %s%n", i + 1, options.get(i).label);
            }

            System.out.print("Choice: ");
            String input = read.nextLine().trim();

            if ("0".equals(input)) {
                adding = false;
            } else {
                int index = parseChoice(input, options.size(), -1); // input validation
                if (index >= 0) {
                    Topping chosen = options.get(index);
                    System.out.print("Add extra " + chosen.label + "? (y/n): ");
                    // flag to indicate additional cost logic
                    boolean isExtra = read.nextLine().trim().equalsIgnoreCase("y");
                    pizza.addTopping(chosen, isExtra);
                    System.out.println("Added " + chosen.label + (isExtra ? " (Extra)" : ""));
                } else {
                    System.out.println("Invalid choice.");
                }
            }
        }
    }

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
