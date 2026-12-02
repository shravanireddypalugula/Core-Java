package com.shravani.polymorphism;

// Q11: Vehicle with startEngine() and stopEngine(); Car and Motorcycle override both
public class VehicleEngineDemo {

    static class Vehicle {
        void startEngine() { System.out.println("Vehicle engine started"); }
        void stopEngine() { System.out.println("Vehicle engine stopped"); }
    }

    static class Car extends Vehicle {
        @Override void startEngine() { System.out.println("Car: press the Start button - engine purrs to life"); }
        @Override void stopEngine() { System.out.println("Car: press the Stop button - engine shuts off"); }
    }

    static class Motorcycle extends Vehicle {
        @Override void startEngine() { System.out.println("Motorcycle: kick-start - engine roars"); }
        @Override void stopEngine() { System.out.println("Motorcycle: turn the key off - engine stops"); }
    }

    public static void main(String[] args) {
        Vehicle[] vehicles = {new Car(), new Motorcycle()};
        for (Vehicle v : vehicles) {
            v.startEngine();
            v.stopEngine();
        }
    }
}
