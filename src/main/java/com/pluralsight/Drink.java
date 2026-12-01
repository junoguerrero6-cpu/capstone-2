package com.pluralsight;

public class Drink {

    private DrinkSizeType size;
    private double price;


    public Drink(DrinkSizeType size, double price) {
        this.size = size;
        this.price = price;

    }

    public DrinkSizeType getSize() {
        return size;
    }

    public double getPrice() {
        return price;
    }
}


