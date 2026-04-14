package edu.unomaha.pizza.burger;

public enum Patty {
    BEEF(3.00),
    CHICKEN(2.50),
    VEGGIE(2.00),
    TURKEY(2.75);

    private final double price;

    Patty(double price) {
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
