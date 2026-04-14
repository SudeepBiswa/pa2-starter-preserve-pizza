package edu.unomaha.pizza.burger;

public enum Bun {
    SESAME(1.00),
    BRIOCHE(1.25),
    WHOLE_WHEAT(1.10),
    GLUTEN_FREE(1.50);

    private final double price;

    Bun(double price) {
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
