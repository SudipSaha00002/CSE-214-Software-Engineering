package com.company;

public class Client {
    public static void main(String[] args) {
        // Initialize menu items
        FoodItem burger = new FoodItem("Burger", 300);
        FoodItem fries = new FoodItem("Fries", 100);
        FoodItem wedges = new FoodItem("Wedges", 150);
        FoodItem shawarma = new FoodItem("Shawarma", 200);
        FoodItem drink = new FoodItem("Drink", 25);

        // Create menu
        Menu menu = new Menu();
        menu.addMenuItem(burger);
        menu.addMenuItem(fries);
        menu.addMenuItem(wedges);
        menu.addMenuItem(shawarma);
        menu.addMenuItem(drink);

        // Create preset combos
        ComboItem combo1 = new ComboItem("Combo1");
        combo1.addItem(burger);
        combo1.addItem(fries);
        combo1.addItem(drink);
        menu.addMenuItem(combo1);

        ComboItem combo2 = new ComboItem("Combo2");
        combo2.addItem(shawarma);
        combo2.addItem(drink);
        menu.addMenuItem(combo2);

        // Display initial menu
        menu.displayMenu();

        // Create a new combo (as shown in PDF example)
        ComboItem superCombo = new ComboItem("SuperCombo");
        superCombo.addItem(combo2);
        superCombo.addItem(burger);
        superCombo.addFreeItem(wedges);
        superCombo.setDiscount(5);

        // Save and display the new combo
        menu.saveCombo(superCombo);
        System.out.println("\nYour combo:");
        System.out.println(superCombo.Details());
    }
}
