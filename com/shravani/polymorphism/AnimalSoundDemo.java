package com.shravani.polymorphism;

// Q1: Animal base class with Sound(); Bird and Cat override it
public class AnimalSoundDemo {

    static class Animal {
        void Sound() { System.out.println("The animal makes a sound"); }
    }

    static class Bird extends Animal {
        @Override
        void Sound() { System.out.println("The bird says: Tweet tweet!"); }
    }

    static class Cat extends Animal {
        @Override
        void Sound() { System.out.println("The cat says: Meow!"); }
    }

    public static void main(String[] args) {
        Animal[] animals = {new Animal(), new Bird(), new Cat()};
        for (Animal a : animals) {
            a.Sound();   // the same call gives a different result for each object
        }
    }
}
