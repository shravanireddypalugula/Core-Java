package com.shravani.inheritance;

// Q6: Animal with move(); Cheetah overrides move() to run
public class AnimalCheetahDemo {

    static class Animal {
        void move() {
            System.out.println("The animal moves");
        }
    }

    static class Cheetah extends Animal {
        @Override
        void move() {
            System.out.println("The cheetah runs at up to 110 km/h!");
        }
    }

    public static void main(String[] args) {
        Animal a = new Animal();
        Animal c = new Cheetah();
        a.move();
        c.move();
    }
}
