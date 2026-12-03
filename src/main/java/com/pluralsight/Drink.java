
package com.pluralsight;

// Represents a drink in the customer's order.
public class Drink implements MenuItem {

    private final DrinkSize size;
    private final String flavor;

    // Constructor receives the drink size and flavor.
    public Drink(DrinkSize size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    // Returns the drink price based on its size.
    @Override
    public double getPrice() {
        return size.getPrice();
    }

    // Returns the drink information for the order.
    @Override
    public String getDescription() {

        return String.format(
                java.util.Locale.US,
                "DRINK\nSize: %s\nFlavor: %s\nPrice: $%.2f",
                size.getLabel(),
                flavor,
                getPrice()
        );
    }
}



