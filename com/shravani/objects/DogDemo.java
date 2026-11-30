package com.shravani.objects;

// Q2: Dog class with name and breed - set with a constructor, then change with setters
public class DogDemo {

    static class Dog {
        private String name;
        private String breed;

        Dog(String name, String breed) {
            this.name = name;
            this.breed = breed;
        }

        public String getName() { return name; }
        public String getBreed() { return breed; }
        public void setName(String name) { this.name = name; }
        public void setBreed(String breed) { this.breed = breed; }
    }

    public static void main(String[] args) {
        Dog d1 = new Dog("Tommy", "Labrador");
        Dog d2 = new Dog("Rocky", "German Shepherd");

        System.out.println("Before: " + d1.getName() + " - " + d1.getBreed());
        System.out.println("Before: " + d2.getName() + " - " + d2.getBreed());

        d1.setName("Bruno");
        d2.setBreed("Golden Retriever");

        System.out.println("After: " + d1.getName() + " - " + d1.getBreed());
        System.out.println("After: " + d2.getName() + " - " + d2.getBreed());
    }
}
