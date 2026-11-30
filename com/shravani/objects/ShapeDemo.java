package com.shravani.objects;

// Q16: Abstract Shape class with Rectangle, Circle and Triangle subclasses
public class ShapeDemo {

    static abstract class Shape {
        abstract double getArea();
        abstract double getPerimeter();
    }

    static class Rectangle extends Shape {
        double width, height;
        Rectangle(double width, double height) { this.width = width; this.height = height; }
        double getArea() { return width * height; }
        double getPerimeter() { return 2 * (width + height); }
    }

    static class Circle extends Shape {
        double radius;
        Circle(double radius) { this.radius = radius; }
        double getArea() { return Math.PI * radius * radius; }
        double getPerimeter() { return 2 * Math.PI * radius; }
    }

    static class Triangle extends Shape {
        double a, b, c;   // the three sides
        Triangle(double a, double b, double c) { this.a = a; this.b = b; this.c = c; }
        double getPerimeter() { return a + b + c; }
        double getArea() {
            double s = getPerimeter() / 2;                       // Heron's formula
            return Math.sqrt(s * (s - a) * (s - b) * (s - c));
        }
    }

    public static void main(String[] args) {
        Shape[] shapes = { new Rectangle(4, 6), new Circle(5), new Triangle(3, 4, 5) };
        for (Shape s : shapes) {
            System.out.printf("%s -> Area: %.2f, Perimeter: %.2f%n",
                    s.getClass().getSimpleName(), s.getArea(), s.getPerimeter());
        }
    }
}
