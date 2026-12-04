# DOUGH-RE-MI

A Java console-based Point of Sale (POS) application built for **DOUGH-RE-MI**, a custom pizza shop. This project automates in-person pizza ordering, replacing paper order slips with an interactive, object-oriented Java application that calculates itemized pricing and generates timestamped order receipts.

---

## Project Architecture & Design Principles

This project serves as an architectural blueprint for clean, modular software design using Java. Key design paradigms implemented include:

*   **Polymorphic Collection Management:** Utilizing models and interfaces inside a `private final List` pattern to secure structural integrity while allowing flexible, runtime behavior.
*   **Encapsulation Security:** Core model state is private, and `Order.getItems()` returns a defensive copy to prevent callers from changing the order's internal collection.
*   **Functional Programming Pipelines:** Leveraging Java Streams and functional string collection collectors (`Collectors.joining`).
*   **Input Defensiveness:** Built-in validation in the pizza menu isolates invalid numeric input without crashing the user interface.

---

## Features
- **Custom Pizza Builder:** Choose from 3 sizes (8" Personal, 12" Medium, 16" Large), 4 crust types (Thin, Regular, Thick, Cauliflower), optional stuffed crust, categorized toppings (Meats, Cheeses, Regular Toppings), extra servings, sauces, and sides.
- **Signature Pizzas:** Start from preconfigured **Margherita** or **Veggie** pizzas via the `SignaturePizzas` factory and customize them further.
- **Drinks & Garlic Knots:** Add Small, Medium, or Large drinks and Garlic Knots to any order.
- **Order Validation:** Enforces checkout rules; an order must contain a pizza, drink, or garlic knots.
- **Timestamped Receipts:** Automatically saves confirmed orders to `receipts/yyyyMMdd-HHmmss.txt` using `BufferedWriter`.

---

## Interesting Code Highlight

One of the cleanest parts of the codebase is `Pizza.getPrice()`, which uses **Java Streams** and `ToppingCategory` enum metadata to calculate base, premium, and extra topping prices without duplicating pricing logic:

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

By storing pricing tiers on `PizzaSize` and category metadata on `Topping`, adding new toppings requires no changes to the pricing calculation.

---

## Building and Running the Application

### Prerequisites

- **Java 17+** (JDK 17 or higher)
- **Maven 3.8+**

Check that both are installed and available on your `PATH`:

```bash
java -version
mvn -version
```

### Build and test

From the repository root (the directory containing `pom.xml`), run the test suite and package the application:

```bash
mvn clean test
mvn package
```

Maven compiles the source into `target/classes`, runs the JUnit 5 tests, and creates `target/dough-re-mi-1.0-SNAPSHOT.jar`.

### Run the console application

The project does not currently configure a runnable JAR manifest. Run the application with the compiled classes on the classpath:

```bash
java -cp target/classes com.pizzalicious.ui.Main
```

Choose **1) New Order** to begin. Follow the prompts to add pizzas, drinks, or garlic knots, then select **Checkout** and confirm to save a receipt. Receipts are written to the `receipts/` directory relative to the current working directory. Choose **0) Exit** from the home menu to quit.

### Run from IntelliJ IDEA

1. Open the repository as a Maven project (select the root `pom.xml` if prompted).
2. Set the project SDK to Java 17 or newer and allow Maven dependencies to load.
3. Run `mvn test` from the Maven tool window, or run `com.pizzalicious.ui.Main` from `src/main/java`.

---

## Directory and Package Structure

The repository follows Maven's standard source layout. Java packages map directly to directories under `src/main/java`:

```text
dough-re-mi/
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   └── java/
    │       └── com/pizzalicious/
    │           ├── models/
    │           │   ├── Drink.java
    │           │   ├── GarlicKnots.java
    │           │   ├── MargheritaPizza.java
    │           │   ├── Order.java
    │           │   ├── OrderItem.java
    │           │   ├── Pizza.java
    │           │   ├── SignaturePizzas.java
    │           │   └── VeggiePizza.java
    │           ├── ui/
    │           │   ├── Main.java
    │           │   └── PizzaMenu.java
    │           └── util/
    │               └── ReceiptManager.java
    └── test/
        └── java/
            └── com/pizzalicious/
                └── OrderAndPizzaTest.java
```

- `com.pizzalicious.ui` contains the console entry point and interactive pizza-building flow.
- `com.pizzalicious.models` contains the order, purchasable items, and signature-pizza factory.
- `com.pizzalicious.util` contains receipt file output.
- `src/test/java` mirrors the Java package structure for automated tests.
- `target/` is generated by Maven; `receipts/` is created at runtime when a confirmed order is saved.

---

## UML Diagrams

### Class diagram

```mermaid
classDiagram
    class OrderItem {
        <<interface>>
        +getPrice() double
        +getDescription() String
    }
    class Order {
        -List~OrderItem~ items
        +addItem(OrderItem item)
        +getItems() List~OrderItem~
        +calculateTotal() double
        +isValidForCheckout() boolean
        +getReceiptText() String
    }
    class Pizza {
        -PizzaSize size
        -CrustType crust
        -boolean stuffedCrust
        -List~Topping~ toppings
        -List~Topping~ extraToppings
        -List~String~ sauces
        -List~String~ sides
        +addTopping(Topping topping, boolean isExtra)
        +getPrice() double
        +getDescription() String
    }
    class Drink {
        -Size size
        -String flavor
        +getPrice() double
        +getDescription() String
    }
    class GarlicKnots {
        +getPrice() double
        +getDescription() String
    }
    class SignaturePizzas {
        <<factory>>
        +margherita() Pizza
        +veggie() Pizza
    }
    class Main {
        +main(String[] args)
    }
    class PizzaMenu {
        +buildPizza(Scanner read) Pizza
    }
    class ReceiptManager {
        +saveReceipt(Order order)
    }

    OrderItem <|.. Pizza
    OrderItem <|.. Drink
    OrderItem <|.. GarlicKnots
    Order o-- "0..*" OrderItem : contains
    SignaturePizzas ..> Pizza : creates
    Main ..> Order : manages
    Main ..> PizzaMenu : invokes
    Main ..> ReceiptManager : saves receipt
    PizzaMenu ..> SignaturePizzas : selects signature
    PizzaMenu ..> Pizza : builds/customizes
    ReceiptManager ..> Order : formats receipt
```

`Order` stores all purchasable entries through the `OrderItem` interface, so pizzas, drinks, and garlic knots can be priced and described polymorphically. `Pizza` includes nested enums for size, crust, and topping metadata (not shown separately in this overview).

### Order and checkout flow

```mermaid
sequenceDiagram
    actor Customer
    participant Main
    participant PizzaMenu
    participant Order
    participant ReceiptManager

    Customer->>Main: Select New Order
    Main->>Order: Create order
    loop Add items
        Customer->>Main: Choose pizza, drink, or garlic knots
        opt Add or customize pizza
            Main->>PizzaMenu: buildPizza(scanner)
            PizzaMenu-->>Main: Pizza
        end
        Main->>Order: addItem(item)
    end
    Customer->>Main: Select Checkout
    Main->>Order: isValidForCheckout()
    alt Order is valid
        Main->>Order: getReceiptText()
        Order-->>Main: Itemized receipt and total
        Main-->>Customer: Display receipt and ask to confirm
        alt Customer confirms
            Main->>ReceiptManager: saveReceipt(order)
            ReceiptManager->>Order: getReceiptText()
            ReceiptManager-->>Customer: Save receipt under receipts/
        else Customer cancels
            Main-->>Customer: Return to home menu
        end
    else Order is empty
        Main-->>Customer: Display validation message
    end
```
