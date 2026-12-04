# DOUGH-RE-MI

A Java console-based Point of Sale (POS) application built for **DOUGH-RE-MI**, a custom pizza shop. This project automates in-person pizza ordering, replacing paper order slips with an interactive, object-oriented Java application that calculates itemized pricing and generates timestamped order receipts.

---

## Project Architecture & Design Principles

This project serves as an architectural blueprint for clean, modular software design using Java. Key design paradigms implemented include:

*   **Polymorphic Collection Management:** Utilizing models and interfaces inside a `private final List` pattern to secure structural integrity while allowing flexible, runtime behavior.
*   **Encapsulation Security:** All core data references use read-only wrappers to prevent external manipulation of internal model state.
*   **Functional Programming Pipelines:** Eliminating procedural manipulation by leveraging Java Streams and functional string collection collectors (`Collectors.joining`).
*   **Input Defensiveness:** Built-in fault-tolerant validation loops (`parseChoice`) that isolate formatting exceptions without crashing the user interface execution thread.

---

## Features
- **Custom Pizza Builder:** Choose from 3 sizes (8" Personal, 12" Medium, 16" Large), 4 crust types (Thin, Regular, Thick, Cauliflower), optional stuffed crust, categorized toppings (Meats, Cheeses, Regular Toppings) with extra servings, sauces, and sides.
- **Signature Pizzas:** Start from preconfigured **Margherita** or **Veggie** pizzas via the `SignaturePizzas` factory and customize them further.
- **Drinks & Garlic Knots:** Add Small, Medium, or Large drinks and Garlic Knots to any order.
- **Order Validation:** Enforces business rules (e.g., orders with 0 pizzas must include at least one drink or garlic knots).
- **Timestamped Receipts:** Automatically saves confirmed orders to `receipts/yyyyMMdd-HHmmss.txt` using `BufferedWriter`.

---

## Interesting Code Highlight

One of the cleanest parts of the codebase is `Pizza.getPrice()`, which uses **Java Streams** and `ToppingCategory` enum metadata to calculate base, premium, and extra topping prices without duplicating logic:

```java
@Override
public double getPrice() {
    double toppingsTotal = toppings.stream()
            .mapToDouble(t -> switch (t.category) {
                case MEAT -> size.meatPrice;
                case CHEESE -> size.cheesePrice;
                case REGULAR -> 0.0;
            })
            .sum();

    double extraToppingsTotal = extraToppings.stream()
            .mapToDouble(t -> switch (t.category) {
                case MEAT -> size.extraMeatPrice;
                case CHEESE -> size.extraCheesePrice;
                case REGULAR -> 0.0;
            })
            .sum();

    return size.basePrice + toppingsTotal + extraToppingsTotal;
}
```
By storing pricing tiers on `PizzaSize` and category metadata on `Topping`, adding new toppings requires zero changes to the pricing calculation.

---

## Building and Running the Application

### Prerequisites
*   **Java 17+** (JDK 17 or higher)
*   **Maven 3.8+** (or IntelliJ IDEA)
