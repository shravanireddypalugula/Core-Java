package com.shravani.abstraction;

// Q11: Abstract class Bird with fly() and makeSound(); Eagle and Hawk
public class BirdDemo {

    static abstract class Bird {
        abstract void fly();
        abstract void makeSound();
    }

    static class Eagle extends Bird {
        void fly() { System.out.println("Eagle soars high on wide wings, riding warm air currents"); }
        void makeSound() { System.out.println("Eagle makes a high-pitched whistle"); }
    }

    static class Hawk extends Bird {
        void fly() { System.out.println("Hawk glides, then dives fast to catch prey"); }
        void makeSound() { System.out.println("Hawk lets out a sharp, raspy screech: kee-eeee-arr!"); }
    }

    public static void main(String[] args) {
        Bird[] birds = {new Eagle(), new Hawk()};
        for (Bird b : birds) {
            b.fly();
            b.makeSound();
        }
    }
}
