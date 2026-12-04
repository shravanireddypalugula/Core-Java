package com.shravani.abstraction;

// Q4: Abstract class Animal with eat() and sleep(); Lion, Tiger and Deer
public class AnimalEatSleepDemo {

    static abstract class Animal {
        abstract void eat();
        abstract void sleep();
    }

    static class Lion extends Animal {
        void eat() { System.out.println("Lion hunts zebras and buffalo in a pride"); }
        void sleep() { System.out.println("Lion sleeps up to 20 hours a day in the shade"); }
    }

    static class Tiger extends Animal {
        void eat() { System.out.println("Tiger hunts deer and wild boar alone at night"); }
        void sleep() { System.out.println("Tiger sleeps about 16 hours a day in dense forest"); }
    }

    static class Deer extends Animal {
        void eat() { System.out.println("Deer grazes on grass, leaves and twigs"); }
        void sleep() { System.out.println("Deer takes short naps and stays alert for predators"); }
    }

    public static void main(String[] args) {
        Animal[] animals = {new Lion(), new Tiger(), new Deer()};
        for (Animal a : animals) {
            a.eat();
            a.sleep();
            System.out.println();
        }
    }
}
