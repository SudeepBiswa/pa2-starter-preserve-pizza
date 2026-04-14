package edu.unomaha.pizza.burger;

public enum Cheese {
    AMERICAN(0.50),
    CHEDDAR(0.60),
    SWISS(0.65),
    PEPPER_JACK(0.70);

    private final double price;

    Cheese(double price) {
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
