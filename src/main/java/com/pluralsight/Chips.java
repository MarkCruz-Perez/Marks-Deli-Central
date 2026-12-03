package com.pluralsight;

// Represents a bag of chips purchased by the customer.
public class Chips implements MenuItem {

    private final String type;

    // Creates chips with the selected type.
    public Chips(String type) {
        this.type = type;
    }

    // All bags of chips cost $1.50.
    @Override
    public double getPrice() {
        return 1.50;
    }

    // Returns the chip description and price.
    @Override
    public String getDescription() {

        return String.format(
                java.util.Locale.US,
                "CHIPS\nType: %s\nPrice: $%.2f",
                type,
                getPrice()
        );
    }
}

