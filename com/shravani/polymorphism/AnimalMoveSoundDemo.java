package com.shravani.polymorphism;

// Q7: Animal with move() and makeSound(); Bird and Panthera override both
public class AnimalMoveSoundDemo {

    static class Animal {
        void move() { System.out.println("The animal moves"); }
        void makeSound() { System.out.println("The animal makes a sound"); }
    }

    static class Bird extends Animal {
        @Override void move() { System.out.println("The bird flies through the sky"); }
        @Override void makeSound() { System.out.println("The bird chirps"); }
    }

    static class Panthera extends Animal {
        @Override void move() { System.out.println("The panthera prowls and sprints"); }
        @Override void makeSound() { System.out.println("The panthera roars"); }
    }

    public static void main(String[] args) {
        Animal[] animals = {new Bird(), new Panthera()};
        for (Animal a : animals) {
            a.move();
            a.makeSound();
        }
    }
}
