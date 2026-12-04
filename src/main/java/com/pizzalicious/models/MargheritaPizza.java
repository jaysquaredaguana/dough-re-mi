package com.pizzalicious.models;

/**
 * Signature Margherita Pizza: 12" Medium, Regular Crust,
 * Mozzarella, Tomatoes, Basil, Marinara, and Olive Oil.
 */
public class MargheritaPizza extends Pizza {
    public MargheritaPizza() { // simply build constructed pizza
        super(PizzaSize.MEDIUM, CrustType.REGULAR, false);
        addTopping(Topping.MOZZARELLA, false);
        addTopping(Topping.TOMATOES, false);
        addTopping(Topping.BASIL, false);
        addSauce("Marinara");
        addSauce("Olive Oil");
    }
}
