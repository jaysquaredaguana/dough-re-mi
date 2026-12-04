package com.pizzalicious.models;

import com.pizzalicious.models.Pizza.CrustType;
import com.pizzalicious.models.Pizza.PizzaSize;
import com.pizzalicious.models.Pizza.Topping;

/**
 * For creating preconfigured, editable Signature Pizza instances.
 */
public class SignaturePizzas {
    private SignaturePizzas() {
        // Utility class
    }

    public static Pizza margherita() {
        Pizza pizza = new Pizza(PizzaSize.MEDIUM, CrustType.REGULAR, false);
        pizza.addTopping(Topping.MOZZARELLA, false);
        pizza.addTopping(Topping.TOMATOES, false);
        pizza.addTopping(Topping.BASIL, false);
        pizza.addSauce("Marinara");
        pizza.addSauce("Olive Oil");
        return pizza;
    }

    public static Pizza veggie() {
        Pizza pizza = new Pizza(PizzaSize.PERSONAL, CrustType.REGULAR, false);
        pizza.addTopping(Topping.BELL_PEPPERS, false);
        pizza.addTopping(Topping.SPINACH, false);
        pizza.addTopping(Topping.OLIVES, false);
        pizza.addTopping(Topping.ONIONS, false);
        pizza.addTopping(Topping.MOZZARELLA, false);
        pizza.addSauce("Marinara");
        return pizza;
    }
}
