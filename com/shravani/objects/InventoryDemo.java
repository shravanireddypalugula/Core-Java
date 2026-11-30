package com.shravani.objects;

import java.util.ArrayList;

// Q13: Inventory class with products; add/remove products and check for low inventory
public class InventoryDemo {

    static class Product {
        String name;
        int quantity;

        Product(String name, int quantity) {
            this.name = name;
            this.quantity = quantity;
        }
    }

    static class Inventory {
        private ArrayList<Product> products = new ArrayList<>();
        private int lowStockLimit = 5;

        void addProduct(Product p) {
            products.add(p);
            System.out.println("Added: " + p.name + " (qty " + p.quantity + ")");
        }

        void removeProduct(String name) {
            for (Product p : products) {
                if (p.name.equalsIgnoreCase(name)) {
                    products.remove(p);
                    System.out.println("Removed: " + name);
                    return;
                }
            }
            System.out.println("Product not found: " + name);
        }

        void checkLowInventory() {
            System.out.println("Low inventory items (below " + lowStockLimit + "):");
            boolean found = false;
            for (Product p : products) {
                if (p.quantity < lowStockLimit) {
                    System.out.println("  " + p.name + " - only " + p.quantity + " left");
                    found = true;
                }
            }
            if (!found) System.out.println("  None");
        }
    }

    public static void main(String[] args) {
        Inventory inv = new Inventory();
        inv.addProduct(new Product("Laptop", 10));
        inv.addProduct(new Product("Mouse", 3));
        inv.addProduct(new Product("Keyboard", 2));
        inv.checkLowInventory();
        inv.removeProduct("Mouse");
        inv.checkLowInventory();
    }
}
