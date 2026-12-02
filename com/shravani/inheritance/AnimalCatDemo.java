package com.shravani.inheritance;

// Q1: Animal class with makeSound(); Cat subclass overrides it
public class AnimalCatDemo {

    static class Animal {
        void makeSound() {
            System.out.println("The animal makes a sound");
        }
    }

    static class Cat extends Animal {
        @Override
        void makeSound() {
            System.out.println("The cat says: Meow!");
        }
    }

    public static void main(String[] args) {
        Animal animal = new Animal();
        Animal cat = new Cat();
        animal.makeSound();
        cat.makeSound();
    }
}
