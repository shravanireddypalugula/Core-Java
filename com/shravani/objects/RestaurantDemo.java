package com.shravani.objects;

import java.util.ArrayList;

// Q18: Restaurant class with menu items, prices and ratings; add/remove items and average rating
public class RestaurantDemo {

    static class Restaurant {
        private ArrayList<String> items = new ArrayList<>();
        private ArrayList<Double> prices = new ArrayList<>();
        private ArrayList<Integer> ratings = new ArrayList<>();

        void addItem(String item, double price) {
            items.add(item);
            prices.add(price);
            System.out.println("Added: " + item + " - $" + price);
        }

        void removeItem(String item) {
            int index = items.indexOf(item);
            if (index != -1) {
                items.remove(index);
                prices.remove(index);
                System.out.println("Removed: " + item);
            } else {
                System.out.println("Item not found: " + item);
            }
        }

        void addRating(int rating) {
            if (rating >= 1 && rating <= 5) ratings.add(rating);
        }

        double getAverageRating() {
            if (ratings.isEmpty()) return 0;
            int sum = 0;
            for (int r : ratings) sum = sum + r;
            return (double) sum / ratings.size();
        }

        void showMenu() {
            System.out.println("Menu:");
            for (int i = 0; i < items.size(); i++) {
                System.out.println("  " + items.get(i) + " - $" + prices.get(i));
            }
        }
    }

    public static void main(String[] args) {
        Restaurant r = new Restaurant();
        r.addItem("Biryani", 12.99);
        r.addItem("Dosa", 8.50);
        r.addItem("Paneer Tikka", 10.00);
        r.removeItem("Dosa");
        r.showMenu();

        r.addRating(5);
        r.addRating(4);
        r.addRating(4);
        System.out.printf("Average rating: %.2f%n", r.getAverageRating());
    }
}
