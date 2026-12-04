package com.shravani.interfaces;

// Q3: Flyable interface with fly_obj(); Spacecraft, Airplane and Helicopter implement it
public class FlyableDemo {

    interface Flyable {
        void fly_obj();
    }

    static class Spacecraft implements Flyable {
        public void fly_obj() { System.out.println("Spacecraft launches with rockets into outer space"); }
    }

    static class Airplane implements Flyable {
        public void fly_obj() { System.out.println("Airplane takes off from a runway using its wings and jet engines"); }
    }

    static class Helicopter implements Flyable {
        public void fly_obj() { System.out.println("Helicopter lifts straight up using its spinning rotor blades"); }
    }

    public static void main(String[] args) {
        Flyable[] flyers = {new Spacecraft(), new Airplane(), new Helicopter()};
        for (Flyable f : flyers) {
            f.fly_obj();
        }
    }
}
