package com.shravani.interfaces;

// Q2: Animal interface with bark(); Dog implements it and prints "Dog is barking"
// Note: the question mentions both bark() and speak() - bark() is used here, since that's the interface method.
public class AnimalBarkDemo {

    interface Animal {
        void bark();
    }

    static class Dog implements Animal {
        @Override
        public void bark() {
            System.out.println("Dog is barking");
        }
    }

    public static void main(String[] args) {
        Animal dog = new Dog();
        dog.bark();
    }
}
