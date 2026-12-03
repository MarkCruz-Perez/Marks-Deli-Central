package com.pluralsight;

import java.util.ArrayList;
import java.util.List;

// Represents one complete customer order.
public class Order {

    // ArrayList allows customers to add multiple products.
    // MenuItem allows sandwiches, drinks, and chips together.
    private final List<MenuItem> items = new ArrayList<>();

    // Adds any product that implements MenuItem.
    public void addItem(MenuItem item) {
        items.add(item);
    }

    // Returns all products in the order.
    public List<MenuItem> getItems() {
        return items;
    }

    // Checks whether the customer ordered a sandwich.
    public boolean hasSandwich() {

        for (MenuItem item : items) {

            if (item instanceof Sandwich) {
                return true;
            }
        }

        return false;
    }

    // Checks whether the order contains a drink or chips.
    public boolean hasDrinkOrChips() {

        for (MenuItem item : items) {

            if (item instanceof Drink || item instanceof Chips) {
                return true;
            }
        }

        return false;
    }

    // Calculates the total cost of all products.
    public double getTotal() {

        double total = 0;

        for (MenuItem item : items) {

            total += item.getPrice();
        }

        return total;
    }

    // Displays every item in the customer's order.
    public void displayOrder() {

        if (items.isEmpty()) {

            System.out.println("Your order is currently empty.");

            return;
        }

        System.out.println("\n========== YOUR ORDER ==========");

        // Display each item in the order.
        for (int i = 0; i < items.size(); i++) {

            System.out.println("\nItem " + (i + 1));

            System.out.println(items.get(i).getDescription());
        }

        // Display the running total.
        System.out.printf(
                "\nCURRENT TOTAL: $%.2f%n",
                getTotal()
        );
    }

    // Builds the text that will be saved in the receipt file.
    public String createReceipt() {

        StringBuilder receipt = new StringBuilder();

        receipt.append("================================\n");
        receipt.append("      MARKS-DELI-CENTRAL\n");
        receipt.append("================================\n\n");

        receipt.append("CUSTOMER RECEIPT\n\n");

        // Add each purchased item to the receipt.
        for (int i = 0; i < items.size(); i++) {

            receipt.append("Item ").append(i + 1).append("\n");

            receipt.append(items.get(i).getDescription());

            receipt.append("\n\n");
        }

        receipt.append("--------------------------------\n");

        receipt.append(String.format(
                java.util.Locale.US,
                "ORDER TOTAL: $%.2f\n",
                getTotal()
        ));

        receipt.append("================================\n");
        receipt.append("Thank you for visiting!\n");

        return receipt.toString();
    }
}



