package com.pluralsight;

// Controls the different screens of the deli application.
public class DeliApp {

    // Runs the application until the customer exits.
    public void run() {

        boolean running = true;

        while (running) {

            System.out.println("\n================================");
            System.out.println("      MARKS-DELI-CENTRAL");
            System.out.println("================================");

            System.out.println("1) New Order");
            System.out.println("0) Exit");

            int choice = ConsoleInput.getInt("Choose an option: ", 0, 1);

            if (choice == 1) {
                startNewOrder();
            } else {
                running = false;
                System.out.println("Thank you for visiting!");
            }
        }

        // Close the scanner when the application exits.
        ConsoleInput.close();
    }

    // Creates a new order and displays the order menu.
    private void startNewOrder() {

        Order order = new Order();

        boolean ordering = true;

        while (ordering) {

            System.out.println("\n========== ORDER SCREEN ==========");

            // Display everything currently in the order.
            order.displayOrder();

            System.out.println("\n1) Add Sandwich");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Chips");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");

            int choice = ConsoleInput.getInt(
                    "Choose an option: ", 0, 4);

            switch (choice) {

                case 1:
                    order.addItem(createSandwich());
                    break;

                case 2:
                    order.addItem(createDrink());
                    break;

                case 3:
                    order.addItem(createChips());
                    break;

                case 4:
                    // Checkout returns true when finished or cancelled.
                    ordering = !checkout(order);
                    break;

                case 0:
                    System.out.println("Order cancelled.");
                    ordering = false;
                    break;

                default:
                    System.out.println("Invalid selection.");
            }
        }
    }

    // Walks the customer through customizing a sandwich.
    private Sandwich createSandwich() {

        System.out.println("\n========== BUILD YOUR SANDWICH ==========");

        // Select bread using the array stored in MenuData.
        String bread = ConsoleInput.selectFromArray(
                "Select your bread:",
                MenuData.BREADS
        );

        // Select sandwich size.
        SandwichSize size = SandwichSize.values()[
                ConsoleInput.getInt(
                        "Select size (1) 4 inch, (2) 8 inch, (3) 12 inch: ",
                        1, 3) - 1
                ];

        // Create a new sandwich.
        Sandwich sandwich = new Sandwich(bread, size);

        // Ask the customer how many of each meat they want.
        System.out.println("\n========== MEATS ==========");

        for (String meat : MenuData.MEATS) {

            int quantity = ConsoleInput.getInt(
                    "How many slices of " + meat + "? (0-10): ", 0, 10);

            if (quantity > 0) {
                sandwich.addMeat(meat, quantity);
            }
        }

        // Ask the customer how many of each cheese they want.
        System.out.println("\n========== CHEESES ==========");

        for (String cheese : MenuData.CHEESES) {

            int quantity = ConsoleInput.getInt(
                    "How many slices of " + cheese + "? (0-10): ", 0, 10);

            if (quantity > 0) {
                sandwich.addCheese(cheese, quantity);
            }
        }

        // Ask about regular toppings.
        System.out.println("\n========== REGULAR TOPPINGS ==========");

        for (String topping : MenuData.REGULAR_TOPPINGS) {

            if (ConsoleInput.getYesNo(
                    "Would you like " + topping + "? (Y/N): ")) {

                sandwich.addRegularTopping(topping);
            }
        }

        // Ask about sauces.
        System.out.println("\n========== SAUCES ==========");

        for (String sauce : MenuData.SAUCES) {

            if (ConsoleInput.getYesNo(
                    "Would you like " + sauce + "? (Y/N): ")) {

                sandwich.addSauce(sauce);
            }
        }

        // Ask about sides.
        System.out.println("\n========== SIDES ==========");

        for (String side : MenuData.SIDES) {

            if (ConsoleInput.getYesNo(
                    "Would you like " + side + "? (Y/N): ")) {

                sandwich.addSide(side);
            }
        }

        // Ask whether the sandwich should be toasted.
        sandwich.setToasted(
                ConsoleInput.getYesNo(
                        "Would you like it toasted? (Y/N): ")
        );

        System.out.printf(
                "Sandwich added! Price: $%.2f%n",
                sandwich.getPrice()
        );

        return sandwich;
    }

    // Creates a drink using the customer's size and flavor choices.
    private Drink createDrink() {

        System.out.println("\n========== ADD DRINK ==========");

        DrinkSize size = DrinkSize.values()[
                ConsoleInput.getInt(
                        "Select drink size (1) Small, (2) Medium, (3) Large: ",
                        1, 3) - 1
                ];

        String flavor = ConsoleInput.getNonEmpty(
                "Enter drink flavor: ");

        Drink drink = new Drink(size, flavor);

        System.out.println("Drink added!");

        return drink;
    }

    // Creates a chips object.
    private Chips createChips() {

        System.out.println("\n========== ADD CHIPS ==========");

        String type = ConsoleInput.getNonEmpty(
                "Enter chip type: ");

        Chips chips = new Chips(type);

        System.out.println("Chips added!");

        return chips;
    }

    // Displays the order and asks the customer to confirm.
    private boolean checkout(Order order) {

        System.out.println("\n========== CHECKOUT ==========");

        // Customers must purchase something.
        if (order.getItems().isEmpty()) {

            System.out.println("Your order is empty.");

            return false;
        }

        // An order without a sandwich must contain drinks or chips.
        if (!order.hasSandwich() && !order.hasDrinkOrChips()) {

            System.out.println(
                    "Orders without sandwiches must include "
                            + "a drink or chips."
            );

            return false;
        }

        // Display all items before confirming.
        order.displayOrder();

        System.out.printf(
                "\nORDER TOTAL: $%.2f%n",
                order.getTotal()
        );

        System.out.println("\n1) Confirm Order");
        System.out.println("0) Cancel Order");

        int choice = ConsoleInput.getInt(
                "Choose an option: ", 0, 1);

        if (choice == 1) {

            try {

                String receipt = ReceiptManager.saveReceipt(order);

                System.out.println("\nOrder confirmed!");
                System.out.println("Receipt saved: " + receipt);

                return true;

            } catch (java.io.IOException e) {

                System.out.println(
                        "Error saving receipt: " + e.getMessage());

                // Keep the order open if receipt saving fails.
                return false;
            }

        } else {

            System.out.println("Order cancelled and deleted.");

            return true;
        }
    }
}



