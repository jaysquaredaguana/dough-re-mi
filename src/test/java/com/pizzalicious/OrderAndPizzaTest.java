package com.pizzalicious;

import com.pizzalicious.models.Drink;
import com.pizzalicious.models.GarlicKnots;
import com.pizzalicious.models.Order;
import com.pizzalicious.models.Pizza;
import com.pizzalicious.models.Pizza.CrustType;
import com.pizzalicious.models.Pizza.PizzaSize;
import com.pizzalicious.models.Pizza.Topping;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderAndPizzaTest {

    @Test
    void testEmptyOrderIsInvalidForCheckout() {
        Order emptyOrder = new Order();
        assertFalse(emptyOrder.isValidForCheckout(),
                "An order with 0 pizzas, 0 drinks, and 0 garlic knots must be invalid.");
        assertEquals(0.00, emptyOrder.calculateTotal(), 0.001);
    }

    @Test
    void testZeroPizzaOrderWithDrinkAndGarlicKnotsIsValid() {
        Order order = new Order();
        order.addItem(new Drink(Drink.Size.MEDIUM, "Sprite")); // $2.50
        order.addItem(new GarlicKnots());                       // $1.50

        assertTrue(order.isValidForCheckout(),
                "An order with 0 pizzas but with a drink and garlic knots must be valid.");
        assertEquals(4.00, order.calculateTotal(), 0.001);
    }

    @Test
    void testPersonal8InchPizzaWithPremiumAndExtraToppings() {
        // Base: $8.50
        // Pepperoni (Meat): $1.00 + Extra: $0.50
        // Mozzarella (Cheese): $0.75 + Extra: $0.30
        // Onions (Regular): $0.00
        Pizza pizza = new Pizza(PizzaSize.PERSONAL, CrustType.THIN, false);
        pizza.addTopping(Topping.PEPPERONI, true);
        pizza.addTopping(Topping.MOZZARELLA, true);
        pizza.addTopping(Topping.ONIONS, false);

        assertEquals(11.05, pizza.getPrice(), 0.001);
    }

    @Test
    void testMedium12InchPizzaWithPremiumAndExtraToppings() {
        // Base: $12.00
        // Sausage (Meat): $2.00 + Extra: $1.00
        // Ricotta (Cheese): $1.50 (no extra)
        // Mushrooms (Regular): $0.00
        Pizza pizza = new Pizza(PizzaSize.MEDIUM, CrustType.REGULAR, true);
        pizza.addTopping(Topping.SAUSAGE, true);
        pizza.addTopping(Topping.RICOTTA, false);
        pizza.addTopping(Topping.MUSHROOMS, false);

        assertEquals(16.50, pizza.getPrice(), 0.001);
    }

    @Test
    void testLarge16InchPizzaWithPremiumAndExtraToppings() {
        // Base: $16.50
        // Bacon (Meat): $3.00 + Extra: $1.50
        // Goat Cheese (Cheese): $2.25 + Extra: $0.90
        // Spinach (Regular): $0.00
        Pizza pizza = new Pizza(PizzaSize.LARGE, CrustType.CAULIFLOWER, false);
        pizza.addTopping(Topping.BACON, true);
        pizza.addTopping(Topping.GOAT_CHEESE, true);
        pizza.addTopping(Topping.SPINACH, false);

        assertEquals(24.15, pizza.getPrice(), 0.001);
    }

    @Test
    void testOrderTotalWithMultipleItems() {
        Order order = new Order();
        order.addItem(new Pizza(PizzaSize.MEDIUM, CrustType.THICK, false)); // $12.00
        order.addItem(new Drink(Drink.Size.LARGE, "Lemonade"));             // $3.00
        order.addItem(new GarlicKnots());                                   // $1.50

        assertTrue(order.isValidForCheckout());
        assertEquals(16.50, order.calculateTotal(), 0.001);
    }
}