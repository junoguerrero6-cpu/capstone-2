package com.pluralsight;

import java.util.ArrayList;
import java.util.List;

public class Sandwich {
    private final String size;   // "4", "8" or "12"
    private final String bread;
    private final List<String> toppings = new ArrayList<>();
    private boolean toasted;

    public Sandwich(String size, String bread) {
        this.size = size;
        this.bread = bread;
    }

    public void addTopping(String topping) {
        toppings.add(topping);
    }

    public void setToasted(boolean toasted) {
        this.toasted = toasted;
    }

    public double getPrice() {
        // TODO 1: get the bread price for this size
        // TODO 2: loop through toppings and add each one's cost
        return 0;
    }

    @Override
    public String toString() {
        // TODO 3: include toppings and price
        return size + "\" " + bread + (toasted ? ", toasted" : "");
    }
}