# Marks-Deli-Central

## Project Description

Marks-Deli-Central is a Java-based Point of Sale (POS) application for a custom sandwich shop. The application allows customers to create customized sandwich orders, add drinks and chips, calculate order totals, and save receipts.

This project was created as part of the Pluralsight Capstone 2: Sandwich Shop Application.

The application uses Object-Oriented Programming (OOP) principles to organize code into separate classes, making the program easier to understand, maintain, and expand.

## Features

### Home Screen
- Start a new order.
- Exit the application.

### Order Screen
- Add customized sandwiches.
- Add drinks.
- Add chips.
- View current order details.
- Calculate the order total.
- Checkout or cancel an order.

### Sandwich Customization
Customers can customize their sandwiches by selecting:

- **Bread:** White, Wheat, Rye, or Wrap.
- **Size:** 4-inch, 8-inch, or 12-inch.
- **Meats:** Steak, Ham, Salami, Roast Beef, Chicken, or Bacon.
- **Cheeses:** American, Provolone, Cheddar, or Swiss.
- **Regular Toppings:** Lettuce, Peppers, Onions, Tomatoes, Jalapenos, Cucumbers, Pickles, Guacamole, or Mushrooms.
- **Sauces:** Mayo, Mustard, Ketchup, Italian, Thousand Island, or Vinaigrette.
- **Sides:** Au Jus or Sauce.
- Option to have the sandwich toasted.

Customers can select extra meat and cheese for an additional charge.

### Drinks and Chips
- Select a drink size: Small, Medium, or Large.
- Enter a drink flavor.
- Select a chip type.

### Checkout and Receipts
- Display all items in the order.
- Display sandwich customizations.
- Calculate the complete order total.
- Confirm or cancel the order.
- Save completed orders as individual text receipts.

Receipts are saved in a folder named `receipts` using the required date and time format:

`yyyyMMdd-HHmmss.txt`

## Technologies Used

- Java
- IntelliJ IDEA
- Java Collections Framework
- Java File Handling
- Object-Oriented Programming

## Object-Oriented Programming Concepts

This project demonstrates the following Java concepts:

| Concept | Implementation |
|---|---|
| Encapsulation | Private fields within classes |
| Abstraction | MenuItem interface |
| Polymorphism | Different products implementing MenuItem |
| Classes and Objects | Sandwich, Drink, Chips, and Order |
| Enums | SandwichSize and DrinkSize |
| Arrays | Menu options stored in MenuData |
| ArrayLists | Products stored in customer orders |
| Methods | Separate methods for application functionality |
| File Handling | Saving receipts to text files |

## Project Structure

```text
Marks-Deli-Central/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── pluralsight/
│                   ├── Main.java
│                   ├── DeliApp.java
│                   ├── ConsoleInput.java
│                   ├── MenuData.java
│                   ├── MenuItem.java
│                   ├── Sandwich.java
│                   ├── SandwichSize.java
│                   ├── Drink.java
│                   ├── DrinkSize.java
│                   ├── Chips.java
│                   ├── Order.java
│                   └── ReceiptManager.java
│
├── receipts/
│
└── README.md
```

## How to Run the Application

1. Clone or download the Marks-Deli-Central project.
2. Open the project in IntelliJ IDEA.
3. Make sure Java 17 or later is configured.
4. Locate the `com.pluralsight` package.
5. Open `Main.java`.
6. Click the green Run button.
7. Follow the instructions displayed in the console.

## Pricing

### Sandwiches

| Item | 4-inch | 8-inch | 12-inch |
|---|---:|---:|---:|
| Bread | $5.50 | $7.00 | $8.50 |
| Meat | $1.00 | $2.00 | $3.00 |
| Extra Meat | $0.50 | $1.00 | $1.50 |
| Cheese | $0.75 | $1.50 | $2.25 |
| Extra Cheese | $0.30 | $0.60 | $0.90 |
| Regular Toppings | Included | Included | Included |

### Other Products

| Product | Price |
|---|---:|
| Small Drink | $2.00 |
| Medium Drink | $2.50 |
| Large Drink | $3.00 |
| Chips | $1.50 |

## Business Rules

- Customers can add multiple sandwiches to an order.
- Customers can add drinks and chips.
- Premium toppings include meat and cheese.
- Additional servings of meat and cheese have extra charges.
- Regular toppings, sauces, and sides are included in the sandwich price.
- Orders without sandwiches must include at least one drink or chips.
- Customers can cancel an order before confirming it.
- Confirmed orders are saved as individual receipt files.

## Author

**Marks-Deli-Central**

Java Capstone Project – Pluralsight Capstone 2.

