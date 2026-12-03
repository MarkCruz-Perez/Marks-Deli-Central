package com.pluralsight;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// Represents one customized sandwich.
public class Sandwich implements MenuItem {

    // Basic sandwich information.
    private final String bread;
    private final SandwichSize size;

    // Maps store premium toppings and their quantities.
    // Example: Steak = 2, Ham = 1.
    private final Map<String, Integer> meats = new LinkedHashMap<>();

    private final Map<String, Integer> cheeses = new LinkedHashMap<>();

    // Lists store regular toppings, sauces, and sides.
    private final List<String> regularToppings = new ArrayList<>();
    private final List<String> sauces = new ArrayList<>();
    private final List<String> sides = new ArrayList<>();

    // Stores whether the sandwich is toasted.
    private boolean toasted;

    // Constructor creates a sandwich with bread and size.
    public Sandwich(String bread, SandwichSize size) {
        this.bread = bread;
        this.size = size;
    }

    // Adds meat and records the quantity selected.
    public void addMeat(String meat, int quantity) {
        meats.put(meat, quantity);
    }

    // Adds cheese and records the quantity selected.
    public void addCheese(String cheese, int quantity) {
        cheeses.put(cheese, quantity);
    }

    // Adds a regular topping to the sandwich.
    public void addRegularTopping(String topping) {
        regularToppings.add(topping);
    }

    // Adds a sauce to the sandwich.
    public void addSauce(String sauce) {
        sauces.add(sauce);
    }

    // Adds a side to the sandwich.
    public void addSide(String side) {
        sides.add(side);
    }

    // Sets whether the sandwich should be toasted.
    public void setToasted(boolean toasted) {
        this.toasted = toasted;
    }

    // Calculates the complete sandwich price.
    @Override
    public double getPrice() {

        // Start with the price of the bread.
        double total = size.getBreadPrice();

        // Charge for the first serving of each meat.
        // Additional servings use the extra meat price.
        for (int quantity : meats.values()) {

            total += size.getMeatPrice();

            total += (quantity - 1) * size.getExtraMeatPrice();
        }

        // Calculate cheese prices using the same approach.
        for (int quantity : cheeses.values()) {

            total += size.getCheesePrice();

            total += (quantity - 1) * size.getExtraCheesePrice();
        }

        // Regular toppings, sauces, and sides are included.
        return total;
    }

    // Creates a readable description of the sandwich.
    @Override
    public String getDescription() {

        StringBuilder description = new StringBuilder();

        description.append("SANDWICH\n");

        description.append("Bread: ").append(bread).append("\n");

        description.append("Size: ")
                .append(size.getLabel()).append("\n");

        description.append("Meats: ")
                .append(formatPremium(meats)).append("\n");

        description.append("Cheeses: ")
                .append(formatPremium(cheeses)).append("\n");

        description.append("Regular Toppings: ")
                .append(formatList(regularToppings)).append("\n");

        description.append("Sauces: ")
                .append(formatList(sauces)).append("\n");

        description.append("Sides: ")
                .append(formatList(sides)).append("\n");

        description.append("Toasted: ")
                .append(toasted ? "Yes" : "No").append("\n");

        description.append(String.format(
                java.util.Locale.US,
                "Price: $%.2f",
                getPrice()
        ));

        return description.toString();
    }

    // Converts premium topping quantities into readable text.
    private String formatPremium(Map<String, Integer> toppings) {

        if (toppings.isEmpty()) {
            return "None";
        }

        StringBuilder result = new StringBuilder();

        for (Map.Entry<String, Integer> entry : toppings.entrySet()) {

            if (result.length() > 0) {
                result.append(", ");
            }

            result.append(entry.getKey())
                    .append(" x")
                    .append(entry.getValue());
        }

        return result.toString();
    }

    // Converts a list of toppings into readable text.
    private String formatList(List<String> toppings) {

        if (toppings.isEmpty()) {
            return "None";
        }

        return String.join(", ", toppings);
    }
}

