package com.shravani.abstraction;

// Q7: Abstract class Vehicle with startEngine() and stopEngine(); Car and Motorcycle
public class VehicleEngineDemo {

    static abstract class Vehicle {
        abstract void startEngine();
        abstract void stopEngine();
    }

    static class Car extends Vehicle {
        void startEngine() { System.out.println("Car: turn the key / press Start - engine starts"); }
        void stopEngine() { System.out.println("Car: press Stop - engine turns off"); }
    }

    static class Motorcycle extends Vehicle {
        void startEngine() { System.out.println("Motorcycle: kick-start - engine roars"); }
        void stopEngine() { System.out.println("Motorcycle: flip the kill switch - engine stops"); }
    }

    public static void main(String[] args) {
        Vehicle[] vehicles = {new Car(), new Motorcycle()};
        for (Vehicle v : vehicles) {
            v.startEngine();
            v.stopEngine();
        }
    }
}
