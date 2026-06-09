package com.company;


import java.util.ArrayList;
import java.util.List;

public class ComboItem implements MenuList{
    private String name;
    private List<MenuList> FoodItem;
    private List<MenuList> freeItems;
    private int discount;

    public ComboItem(String name) {
        this.name = name;
        this.FoodItem = new ArrayList();
        this.freeItems = new ArrayList();
        this.discount = 0;
    }

    public void addItem(MenuList item) {
        FoodItem.add(item);
    }

    public void removeItem(MenuList item) {
        FoodItem.remove(item);
    }

    public void addFreeItem(MenuList item) {
        freeItems.add(item);
    }

    public void setDiscount(int number) {
        this.discount = number;
    }

    @Override
    public int Price() {
        int total = 0;
        for (MenuList item : FoodItem) {
            total += item.Price();
        }

        if (discount > 0) {
            double discountAmount = (total * discount) / 100.0;
            total = total - (int)discountAmount;
        }
        return total;
    }

    @Override
    public String Name() {
        return name;
    }

    @Override
    public String Details() {
        StringBuilder details = new StringBuilder(name + "\n");
        for (MenuList item : FoodItem) {
            details.append("- ").append(item.Details()).append("\n");
        }

        for (MenuList item : FoodItem) {
            details.append("- ").append(item.Name()).append(" (Free!!!)\n");
        }

        details.append("Total - ").append(Price()).append("tk");

        if (discount > 0) {
            int beforeDiscount = 0;
            for (MenuList item : FoodItem) {
                beforeDiscount += item.Price();
            }
            details.append("\nDiscount - ").append(discount).append("%");
            details.append("\nDiscounted total - ").append(Price()).append("tk");
        }

        return details.toString();

    }

}
