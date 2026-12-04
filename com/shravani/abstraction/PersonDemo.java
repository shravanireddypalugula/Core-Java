package com.shravani.abstraction;

// Q8: Abstract class Person with eat() and exercise(); Athlete and LazyPerson
public class PersonDemo {

    static abstract class Person {
        protected String name;
        Person(String name) { this.name = name; }

        abstract void eat();
        abstract void exercise();
    }

    static class Athlete extends Person {
        Athlete(String name) { super(name); }
        void eat() { System.out.println(name + " eats balanced, high-protein meals"); }
        void exercise() { System.out.println(name + " trains for 2 hours every day"); }
    }

    static class LazyPerson extends Person {
        LazyPerson(String name) { super(name); }
        void eat() { System.out.println(name + " snacks on chips in front of the TV"); }
        void exercise() { System.out.println(name + " walks only from the couch to the fridge"); }
    }

    public static void main(String[] args) {
        Person[] people = {new Athlete("Arjun"), new LazyPerson("Bheema")};
        for (Person p : people) {
            p.eat();
            p.exercise();
        }
    }
}
