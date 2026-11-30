package com.shravani.objects;

// Q1: Person class with name and age, set using a constructor
public class PersonDemo {

    static class Person {
        private String name;
        private int age;

        Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public String getName() { return name; }
        public int getAge() { return age; }
    }

    public static void main(String[] args) {
        Person p1 = new Person("Rama", 30);
        Person p2 = new Person("Sita", 28);

        System.out.println("Name: " + p1.getName() + ", Age: " + p1.getAge());
        System.out.println("Name: " + p2.getName() + ", Age: " + p2.getAge());
    }
}
