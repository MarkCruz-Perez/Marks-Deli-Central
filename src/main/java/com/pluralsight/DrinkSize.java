package com.pluralsight;

// Defines the available drink sizes and prices.
public enum DrinkSize {

    SMALL("Small", 2.00),
    MEDIUM("Medium", 2.50),
    LARGE("Large", 3.00);

    // Information for each drink size.
    private final String label;
    private final double price;

    // Assigns a name and price to each size.
    DrinkSize(String label, double price) {
        this.label = label;
        this.price = price;
    }

    public String getLabel() {
        return label;
    }

    public double getPrice() {
        return price;
    }
}

