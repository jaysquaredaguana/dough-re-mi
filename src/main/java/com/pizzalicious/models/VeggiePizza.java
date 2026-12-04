package com.pizzalicious.models;

/**
 * Signature Veggie Pizza: 8" Personal, Regular Crust,
 * Bell Peppers, Spinach, Olives, Onions, Mozzarella, and Marinara.
 */
public class VeggiePizza extends Pizza {
    public VeggiePizza() {
        super(PizzaSize.PERSONAL, CrustType.REGULAR, false);
        addTopping(Topping.BELL_PEPPERS, false);
        addTopping(Topping.SPINACH, false);
        addTopping(Topping.OLIVES, false);
        addTopping(Topping.ONIONS, false);
        addTopping(Topping.MOZZARELLA, false);
        addSauce("Marinara");
    }
}
