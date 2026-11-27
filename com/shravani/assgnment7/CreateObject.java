package com.shravani.assgnment7;

// Basic Q9: Ways to create an object in Java
public class CreateObject implements Cloneable {
    String message;

    CreateObject() {
        message = "Hello";
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public static void main(String[] args) throws Exception {
        // 1. Using the new keyword (most common)
        CreateObject obj1 = new CreateObject();
        System.out.println("1. new keyword: " + obj1.message);

        // 2. Using clone()
        CreateObject obj2 = (CreateObject) obj1.clone();
        System.out.println("2. clone(): " + obj2.message);

        // 3. Using reflection (getDeclaredConstructor().newInstance())
        CreateObject obj3 = CreateObject.class.getDeclaredConstructor().newInstance();
        System.out.println("3. reflection: " + obj3.message);
    }
}
