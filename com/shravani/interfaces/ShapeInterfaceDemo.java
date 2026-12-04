package com.shravani.interfaces;

// Q1: Shape interface with getArea(); Rectangle, Circle and Triangle implement it
public class ShapeInterfaceDemo {

    interface Shape {
        double getArea();
    }

    static class Rectangle implements Shape {
        double length, width;
        Rectangle(double length, double width) { this.length = length; this.width = width; }
        public double getArea() { return length * width; }
    }

    static class Circle implements Shape {
        double radius;
        Circle(double radius) { this.radius = radius; }
        public double getArea() { return Math.PI * radius * radius; }
    }

    static class Triangle implements Shape {
        double base, height;
        Triangle(double base, double height) { this.base = base; this.height = height; }
        public double getArea() { return 0.5 * base * height; }
    }

    public static void main(String[] args) {
        Shape[] shapes = {new Rectangle(5, 4), new Circle(3), new Triangle(6, 8)};
        for (Shape s : shapes) {
            System.out.printf("%s area: %.2f%n", s.getClass().getSimpleName(), s.getArea());
        }
    }
}
