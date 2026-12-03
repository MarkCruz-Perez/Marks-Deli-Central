package com.pluralsight;

public class DeliApp {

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




        }

}
