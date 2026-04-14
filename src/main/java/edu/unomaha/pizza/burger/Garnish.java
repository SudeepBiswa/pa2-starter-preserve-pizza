package edu.unomaha.pizza.burger;

public enum Garnish {
    LETTUCE(0.20),
    TOMATO(0.25),
    PICKLES(0.20),
    ONIONS(0.20);

    private final double price;

    Garnish(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return BunFormat.format(name());
    }
}
