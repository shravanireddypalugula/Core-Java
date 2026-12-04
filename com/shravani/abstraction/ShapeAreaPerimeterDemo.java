package com.shravani.abstraction;

// Q2: Abstract class Shape with calculateArea() and calculatePerimeter(); Circle and Triangle
public class ShapeAreaPerimeterDemo {

    static abstract class Shape {
        abstract double calculateArea();
        abstract double calculatePerimeter();
    }

    static class Circle extends Shape {
        double radius;
        Circle(double radius) { this.radius = radius; }
        double calculateArea() { return Math.PI * radius * radius; }
        double calculatePerimeter() { return 2 * Math.PI * radius; }
    }

    static class Triangle extends Shape {
        double a, b, c;   // three sides
        Triangle(double a, double b, double c) { this.a = a; this.b = b; this.c = c; }
        double calculatePerimeter() { return a + b + c; }
        double calculateArea() {
            double s = calculatePerimeter() / 2;   // Heron's formula
            return Math.sqrt(s * (s - a) * (s - b) * (s - c));
        }
    }

    public static void main(String[] args) {
        Shape[] shapes = {new Circle(6), new Triangle(5, 6, 7)};
        for (Shape s : shapes) {
            System.out.printf("%s -> Area: %.2f, Perimeter: %.2f%n",
                    s.getClass().getSimpleName(), s.calculateArea(), s.calculatePerimeter());
        }
    }
}
