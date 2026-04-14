package edu.unomaha.pizza;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import edu.unomaha.pizza.burger.Bun;
import edu.unomaha.pizza.burger.Burger;
import edu.unomaha.pizza.burger.Cheese;
import edu.unomaha.pizza.burger.Garnish;
import edu.unomaha.pizza.burger.Patty;
import edu.unomaha.pizza.crust.ThinCrust;
import edu.unomaha.pizza.sauce.TomatoSauce;
import edu.unomaha.pizza.topping.MozzarellaTopping;
import edu.unomaha.pizza.topping.PepperoniTopping;

public class PizzaMain {
    public static void main(String[] args) {
        Pizza pizza = new Pizza();
        ThinCrust crust = new ThinCrust();
        crust.setIngredient("Flour");
        pizza.setCrust(crust);
        pizza.setSauce(new TomatoSauce());
        PepperoniTopping pepperoni = new PepperoniTopping();
        pepperoni.setSpiciness(4);
        pizza.addTopping(pepperoni);
        pizza.addTopping(new MozzarellaTopping());

        Burger burger = new Burger(Bun.BRIOCHE);
        burger.addPatty(Patty.BEEF);
        burger.addPatty(Patty.BEEF);
        burger.addCheese(Cheese.CHEDDAR);
        burger.addCheese(Cheese.PEPPER_JACK);
        burger.addGarnish(Garnish.LETTUCE);
        burger.addGarnish(Garnish.TOMATO);
        burger.addGarnish(Garnish.PICKLES);

        List<MenuItem> order = new ArrayList<>();
        order.add(pizza);
        order.add(burger);
        order.sort(Comparator.comparing(MenuItem::getPrice));

        double grandTotal = 0.0;

        System.out.println("Receipt");
        System.out.println("-------");
        for (MenuItem item : order) {
            System.out.printf("%s $%.2f%n", item.toNiceString(), item.getPrice());
            grandTotal += item.getPrice();
        }
        System.out.println("-------");
        System.out.printf("Grand Total: $%.2f%n", grandTotal);
    }
}
