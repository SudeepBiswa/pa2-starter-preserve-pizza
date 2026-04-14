package edu.unomaha.pizza.burger;

import java.util.ArrayList;
import java.util.List;

import edu.unomaha.pizza.AbstractMenuItem;

public class Burger extends AbstractMenuItem {
    private static final int MAX_COUNT_PER_COMPONENT = 4;

    private Bun bun;
    private List<Patty> patties;
    private List<Cheese> cheeses;
    private List<Garnish> garnishes;

    public Burger(Bun bun) {
        this.bun = bun;
        this.patties = new ArrayList<>();
        this.cheeses = new ArrayList<>();
        this.garnishes = new ArrayList<>();
    }

    public Bun getBun() {
        return bun;
    }

    public void setBun(Bun bun) {
        this.bun = bun;
    }

    public List<Patty> getPatties() {
        return patties;
    }

    public List<Cheese> getCheeses() {
        return cheeses;
    }

    public List<Garnish> getGarnishes() {
        return garnishes;
    }

    public void addPatty(Patty p) {
        ensureCapacity(patties, "patties");
        patties.add(p);
    }

    public void addCheese(Cheese c) {
        ensureCapacity(cheeses, "cheeses");
        cheeses.add(c);
    }

    public void addGarnish(Garnish g) {
        ensureCapacity(garnishes, "garnishes");
        garnishes.add(g);
    }

    @Override
    public Double getPrice() {
        double total = bun.getPrice();

        for (Patty patty : patties) {
            total += patty.getPrice();
        }

        for (Cheese cheese : cheeses) {
            total += cheese.getPrice();
        }

        for (Garnish garnish : garnishes) {
            total += garnish.getPrice();
        }

        return total;
    }

    @Override
    public String toNiceString() {
        return "Burger is: " + toString();
    }

    @Override
    public String toString() {
        StringBuilder description = new StringBuilder();
        description.append(bun).append(" bun");

        if (!patties.isEmpty()) {
            description.append(", patties: ").append(joinItems(patties));
        }

        if (!cheeses.isEmpty()) {
            description.append(", cheeses: ").append(joinItems(cheeses));
        }

        if (!garnishes.isEmpty()) {
            description.append(", garnishes: ").append(joinItems(garnishes));
        }

        return description.toString();
    }

    private static String joinItems(List<?> items) {
        StringBuilder joined = new StringBuilder();

        for (int i = 0; i < items.size(); i++) {
            if (i > 0) {
                joined.append(", ");
            }
            joined.append(items.get(i));
        }

        return joined.toString();
    }

    private static void ensureCapacity(List<?> components, String componentName) {
        if (components.size() >= MAX_COUNT_PER_COMPONENT) {
            throw new IllegalStateException("Burger cannot have more than 4 " + componentName + ".");
        }
    }
}
