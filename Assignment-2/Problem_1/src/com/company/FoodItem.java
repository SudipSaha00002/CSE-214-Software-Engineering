package com.company;

public class FoodItem implements MenuList {
    private String name;
    private int price;

    public FoodItem(String name, int price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public int Price() {
        return price;
    }

    @Override
    public String Name() {
        return name;
    }

    @Override
    public String Details() {
        return name + " - " + price + "tk";
    }
}

