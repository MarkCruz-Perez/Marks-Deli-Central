package com.pluralsight;

// Stores sandwich sizes and their associated prices.
public enum SandwichSize {

    FOUR("4 inch", 5.50, 1.00, 0.50, 0.75, 0.30),

    EIGHT("8 inch", 7.00, 2.00, 1.00, 1.50, 0.60),

    TWELVE("12 inch", 8.50, 3.00, 1.50, 2.25, 0.90);

    // Price information for each sandwich size.
    private final String label;
    private final double breadPrice;
    private final double meatPrice;
    private final double extraMeatPrice;
    private final double cheesePrice;
    private final double extraCheesePrice;

    // Constructor assigns prices to each sandwich size.
    SandwichSize(
            String label,
            double breadPrice,
            double meatPrice,
            double extraMeatPrice,
            double cheesePrice,
            double extraCheesePrice) {

        this.label = label;
        this.breadPrice = breadPrice;
        this.meatPrice = meatPrice;
        this.extraMeatPrice = extraMeatPrice;
        this.cheesePrice = cheesePrice;
        this.extraCheesePrice = extraCheesePrice;
    }

    public String getLabel() {
        return label;
    }

    public double getBreadPrice() {
        return breadPrice;
    }

    public double getMeatPrice() {
        return meatPrice;
    }

    public double getExtraMeatPrice() {
        return extraMeatPrice;
    }

    public double getCheesePrice() {
        return cheesePrice;
    }

    public double getExtraCheesePrice() {
        return extraCheesePrice;
    }
}

