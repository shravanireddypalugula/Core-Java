package com.shravani.encapsulation;

// Q1: Person with private name, age and country, plus public getters and setters
public class PersonDemo {

    static class Person {
        private String name;
        private int age;
        private String country;

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public int getAge() { return age; }
        public void setAge(int age) {
            if (age >= 0) {
                this.age = age;
            } else {
                System.out.println("Age cannot be negative");
            }
        }

        public String getCountry() { return country; }
        public void setCountry(String country) { this.country = country; }
    }

    public static void main(String[] args) {
        Person p = new Person();
        p.setName("Shravani");
        p.setAge(28);
        p.setCountry("India");
        System.out.println("Name: " + p.getName() + ", Age: " + p.getAge() + ", Country: " + p.getCountry());

        p.setAge(-5);                  // rejected by the setter
        p.setCountry("USA");
        System.out.println("Name: " + p.getName() + ", Age: " + p.getAge() + ", Country: " + p.getCountry());
    }
}
