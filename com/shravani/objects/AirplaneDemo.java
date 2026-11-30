package com.shravani.objects;

import java.time.LocalTime;

// Q12: Airplane class with flight number, destination, departure time; check status and delay
public class AirplaneDemo {

    static class Airplane {
        private String flightNumber;
        private String destination;
        private LocalTime departureTime;
        private int delayMinutes = 0;

        Airplane(String flightNumber, String destination, LocalTime departureTime) {
            this.flightNumber = flightNumber;
            this.destination = destination;
            this.departureTime = departureTime;
        }

        void delay(int minutes) {
            delayMinutes = delayMinutes + minutes;
            System.out.println("Flight " + flightNumber + " delayed by " + minutes + " minutes");
        }

        String checkStatus() {
            if (delayMinutes == 0) {
                return "On Time - departs " + departureTime;
            }
            return "Delayed by " + delayMinutes + " minutes - new departure " + departureTime.plusMinutes(delayMinutes);
        }
    }

    public static void main(String[] args) {
        Airplane flight = new Airplane("AI101", "New York", LocalTime.of(14, 30));
        System.out.println("Flight AI101 to New York: " + flight.checkStatus());
        flight.delay(45);
        System.out.println("Flight AI101 to New York: " + flight.checkStatus());
    }
}
