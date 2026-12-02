package com.shravani.inheritance;

// Q2: Vehicle class with drive(); Car subclass overrides it to print "Repairing a car"
public class VehicleCarDemo {

    static class Vehicle {
        void drive() {
            System.out.println("Driving a vehicle");
        }
    }

    static class Car extends Vehicle {
        @Override
        void drive() {
            System.out.println("Repairing a car");
        }
    }

    public static void main(String[] args) {
        Vehicle v = new Vehicle();
        Vehicle c = new Car();
        v.drive();
        c.drive();
    }
}
