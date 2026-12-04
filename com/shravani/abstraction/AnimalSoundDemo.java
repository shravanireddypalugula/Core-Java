package com.shravani.abstraction;

// Q1: Abstract class Animal with abstract sound(); Lion and Tiger implement it
public class AnimalSoundDemo {

    static abstract class Animal {
        abstract void sound();
    }

    static class Lion extends Animal {
        void sound() { System.out.println("Lion roars: ROAR!"); }
    }

    static class Tiger extends Animal {
        void sound() { System.out.println("Tiger growls: GRRR!"); }
    }

    public static void main(String[] args) {
        // Animal a = new Animal();   // not allowed - you can't create an object of an abstract class
        Animal lion = new Lion();
        Animal tiger = new Tiger();
        lion.sound();
        tiger.sound();
    }
}
