package com.shravani.polymorphism;

// Q10: Animal with eat() and sound(); Lion, Tiger and Panther override both
public class BigCatsDemo {

    static class Animal {
        void eat() { System.out.println("The animal eats food"); }
        void sound() { System.out.println("The animal makes a sound"); }
    }

    static class Lion extends Animal {
        @Override void eat() { System.out.println("The lion eats zebras and antelopes"); }
        @Override void sound() { System.out.println("The lion roars loudly"); }
    }

    static class Tiger extends Animal {
        @Override void eat() { System.out.println("The tiger eats deer and wild boar"); }
        @Override void sound() { System.out.println("The tiger growls"); }
    }

    static class Panther extends Animal {
        @Override void eat() { System.out.println("The panther eats monkeys and birds"); }
        @Override void sound() { System.out.println("The panther hisses and snarls"); }
    }

    public static void main(String[] args) {
        Animal[] animals = {new Lion(), new Tiger(), new Panther()};
        for (Animal a : animals) {
            a.eat();
            a.sound();
            System.out.println();
        }
    }
}
