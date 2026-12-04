package com.shravani.abstraction;

// Q10: Abstract class Shape2D with draw() and resize(); Rectangle and Circle
public class Shape2DDemo {

    static abstract class Shape2D {
        abstract void draw();
        abstract void resize(double factor);
    }

    static class Rectangle extends Shape2D {
        double width, height;
        Rectangle(double width, double height) { this.width = width; this.height = height; }

        void draw() { System.out.println("Drawing a rectangle " + width + " x " + height); }

        void resize(double factor) {
            width = width * factor;
            height = height * factor;
            System.out.println("Rectangle resized by " + factor + "x");
        }
    }

    static class Circle extends Shape2D {
        double radius;
        Circle(double radius) { this.radius = radius; }

        void draw() { System.out.println("Drawing a circle with radius " + radius); }

        void resize(double factor) {
            radius = radius * factor;
            System.out.println("Circle resized by " + factor + "x");
        }
    }

    public static void main(String[] args) {
        Shape2D[] shapes = {new Rectangle(4, 2), new Circle(3)};
        for (Shape2D s : shapes) {
            s.draw();
            s.resize(2);
            s.draw();
        }
    }
}
