package com.shravani.objects;

import java.util.ArrayList;

// Q19: Class with methods to search flights and hotels, and to book/cancel reservations
public class ReservationSystemDemo {

    static class ReservationSystem {
        private String[] flights = {"AI101 Hyderabad-Delhi", "AI202 Delhi-Mumbai", "AI303 Hyderabad-Mumbai"};
        private String[] hotels = {"Taj Hyderabad", "Oberoi Mumbai", "ITC Delhi"};
        private ArrayList<String> reservations = new ArrayList<>();

        void searchFlights(String city) {
            System.out.println("Flights for '" + city + "':");
            for (String f : flights) {
                if (f.toLowerCase().contains(city.toLowerCase())) System.out.println("  " + f);
            }
        }

        void searchHotels(String city) {
            System.out.println("Hotels in '" + city + "':");
            for (String h : hotels) {
                if (h.toLowerCase().contains(city.toLowerCase())) System.out.println("  " + h);
            }
        }

        void book(String item) {
            reservations.add(item);
            System.out.println("Booked: " + item);
        }

        void cancel(String item) {
            if (reservations.remove(item)) System.out.println("Cancelled: " + item);
            else System.out.println("No reservation found for: " + item);
        }

        void showReservations() {
            System.out.println("Your reservations: " + reservations);
        }
    }

    public static void main(String[] args) {
        ReservationSystem rs = new ReservationSystem();
        rs.searchFlights("Mumbai");
        rs.searchHotels("Mumbai");
        rs.book("AI202 Delhi-Mumbai");
        rs.book("Oberoi Mumbai");
        rs.showReservations();
        rs.cancel("AI202 Delhi-Mumbai");
        rs.showReservations();
    }
}
