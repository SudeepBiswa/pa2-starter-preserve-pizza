package edu.unomaha.pizza;

import static org.junit.Assert.assertEquals;

import edu.unomaha.pizza.burger.Bun;
import edu.unomaha.pizza.burger.Burger;
import edu.unomaha.pizza.burger.Cheese;
import edu.unomaha.pizza.burger.Garnish;
import edu.unomaha.pizza.burger.Patty;
import edu.unomaha.pizza.crust.ThickCrust;
import edu.unomaha.pizza.crust.ThinCrust;
import edu.unomaha.pizza.sauce.AlfredoSauce;
import edu.unomaha.pizza.sauce.TomatoSauce;
import edu.unomaha.pizza.topping.MozzarellaTopping;
import edu.unomaha.pizza.topping.MushroomTopping;
import edu.unomaha.pizza.topping.PepperoniTopping;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;

/**
 * Unit tests for pizza and burger pricing behavior.
 */
public class PizzaOrderTest {
    private static final double DELTA = 0.0001;

    /**
     * Verifies that adding a topping increases pizza price by that topping's price.
     */
    @Test
    public void pizzaPriceIncreasesByToppingPriceWhenToppingIsAdded() {
        Pizza pizza = createBasePizza();
        double originalPrice = pizza.getPrice();
        MozzarellaTopping mozzarellaTopping = new MozzarellaTopping();

        pizza.addTopping(mozzarellaTopping);

        assertEquals(originalPrice + mozzarellaTopping.getPrice(), pizza.getPrice(), DELTA);
    }

    /**
     * Verifies that a pizza's price equals the sum of crust, sauce, and toppings.
     */
    @Test
    public void pizzaPriceMatchesSumOfAllPizzaComponents() {
        ThinCrust crust = new ThinCrust();
        crust.setIngredient("Flour");
        TomatoSauce sauce = new TomatoSauce();
        PepperoniTopping pepperoniTopping = new PepperoniTopping();
        MushroomTopping mushroomTopping = new MushroomTopping();
        MozzarellaTopping mozzarellaTopping = new MozzarellaTopping();
        Pizza pizza = new Pizza();

        pizza.setCrust(crust);
        pizza.setSauce(sauce);
        pizza.addTopping(pepperoniTopping);
        pizza.addTopping(mushroomTopping);
        pizza.addTopping(mozzarellaTopping);

        double expectedPrice =
                crust.getPrice()
                        + sauce.getPrice()
                        + pepperoniTopping.getPrice()
                        + mushroomTopping.getPrice()
                        + mozzarellaTopping.getPrice();

        assertEquals(expectedPrice, pizza.getPrice(), DELTA);
    }

    /**
     * Verifies that adding an assembled pizza increases the order total by that pizza's price.
     */
    @Test
    public void orderTotalIncreasesByPizzaPriceAfterAssemblingPizza() {
        List<MenuItem> order = new ArrayList<>();
        double originalTotal = calculateOrderTotal(order);
        Pizza pizza = createSpecialtyPizza();

        order.add(pizza);

        assertEquals(originalTotal + pizza.getPrice(), calculateOrderTotal(order), DELTA);
    }

    /**
     * Verifies that adding an assembled burger increases the order total by that burger's price.
     */
    @Test
    public void orderTotalIncreasesByBurgerPriceAfterAssemblingBurger() {
        List<MenuItem> order = new ArrayList<>();
        double originalTotal = calculateOrderTotal(order);
        Burger burger = createBurger();

        order.add(burger);

        assertEquals(originalTotal + burger.getPrice(), calculateOrderTotal(order), DELTA);
    }

    /**
     * Verifies that adding two pizzas increases the order total by the sum of both pizzas.
     */
    @Test
    public void orderTotalIncreasesBySumOfTwoPizzasAfterAssemblingTwoPizzas() {
        List<MenuItem> order = new ArrayList<>();
        Pizza firstPizza = createBasePizza();
        Pizza secondPizza = createSpecialtyPizza();

        order.add(firstPizza);
        order.add(secondPizza);

        assertEquals(
                firstPizza.getPrice() + secondPizza.getPrice(),
                calculateOrderTotal(order),
                DELTA);
    }

    /**
     * Creates a simple pizza for pricing tests.
     *
     * @return a pizza with crust and sauce
     */
    private Pizza createBasePizza() {
        ThinCrust crust = new ThinCrust();
        crust.setIngredient("Flour");
        Pizza pizza = new Pizza();
        pizza.setCrust(crust);
        pizza.setSauce(new TomatoSauce());
        return pizza;
    }

    /**
     * Creates a pizza with multiple toppings for order total tests.
     *
     * @return a fully assembled pizza
     */
    private Pizza createSpecialtyPizza() {
        ThickCrust crust = new ThickCrust();
        crust.setIngredient("Flour");
        PepperoniTopping pepperoniTopping = new PepperoniTopping();
        pepperoniTopping.setSpiciness(3);
        Pizza pizza = new Pizza();

        pizza.setCrust(crust);
        pizza.setSauce(new AlfredoSauce());
        pizza.addTopping(pepperoniTopping);
        pizza.addTopping(new MushroomTopping());
        pizza.addTopping(new MozzarellaTopping());

        return pizza;
    }

    /**
     * Creates a burger with multiple aggregated components for order total tests.
     *
     * @return a fully assembled burger
     */
    private Burger createBurger() {
        Burger burger = new Burger(Bun.BRIOCHE);
        burger.addPatty(Patty.BEEF);
        burger.addCheese(Cheese.CHEDDAR);
        burger.addGarnish(Garnish.LETTUCE);
        burger.addGarnish(Garnish.TOMATO);
        return burger;
    }

    /**
     * Calculates the total price of an order.
     *
     * @param order the menu items in the order
     * @return the sum of all menu item prices
     */
    private double calculateOrderTotal(List<MenuItem> order) {
        double total = 0.0;

        for (MenuItem item : order) {
            total += item.getPrice();
        }

        return total;
    }
}
