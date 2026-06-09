package com.company;

import java.util.ArrayList;
import java.util.List;

public class Menu {
    private List<MenuList> menuItems;
    private List<ComboItem> savedCombos;

    public Menu() {
        this.menuItems = new ArrayList();
        this.savedCombos = new ArrayList();
    }

    public void displayMenu() {
        System.out.println("Menu:");
        for (MenuList item : menuItems) {
            System.out.println(item.Details());
        }
        if (!savedCombos.isEmpty()) {
            System.out.println("\nSaved Combos:");
            for (ComboItem combo : savedCombos) {
                System.out.println(combo.Details());
                System.out.println();
            }
        }
    }

    public void addMenuItem(MenuList item) {
        menuItems.add(item);
    }
    public void removeItem(MenuList item) {
        menuItems.remove(item);
    }
    public void saveCombo(ComboItem combo) {
        savedCombos.add(combo);
    }
    public void removeCombo(ComboItem combo) {
        savedCombos.remove(combo);
    }
}

