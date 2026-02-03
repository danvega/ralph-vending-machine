package dev.danvega;

public enum Product {
    COLA("Cola", 1.50),
    DIET_COLA("Diet Cola", 1.50),
    WATER("Water", 1.00),
    ORANGE_JUICE("Orange Juice", 2.00),
    CHIPS("Chips", 1.25),
    CANDY_BAR("Candy Bar", 1.50),
    GUM("Gum", 0.75);

    private final String displayName;
    private final double price;

    Product(String displayName, double price) {
        this.displayName = displayName;
        this.price = price;
    }

    public String getDisplayName() {
        return displayName;
    }

    public double getPrice() {
        return price;
    }
}
