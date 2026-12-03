package com.pluralsight;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

public class Main {

    // Scanner is shared throughout the application for console input.
    private static final Scanner scanner = new Scanner(System.in);

    // Lists of available sandwich options.
    private static final List<String> MEATS = Arrays.asList(
            "Steak", "Ham", "Salami",
            "Roast Beef", "Chicken", "Bacon"
    );


    private static final List<String> CHEESES = Arrays.asList(
            "American", "Provolone", "Cheddar", "Swiss"
    );

    private static final List<String> REGULAR_TOPPINGS = Arrays.asList(
            "Lettuce", "Peppers", "Onions", "Tomatoes",
            "Jalapenos", "Cucumbers", "Pickles",
            "Guacamole", "Mushrooms"
    );

    private static final List<String> SAUCES = Arrays.asList(
            "Mayo", "Mustard", "Ketchup",
            "Italian", "Thousand Island", "Vinaigrette"
    );

    private static final List<String> SIDES = Arrays.asList(
            "Au Jus", "Sauce"
    );






}
