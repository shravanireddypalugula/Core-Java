package com.shravani.polymorphism;

// Q6: Shape with getArea() and getPerimeter(); Circle, Rectangle and Triangle override both
public class ShapeAreaPerimeterDemo {

    static class Shape {
        double getArea() { return 0; }
        double getPerimeter() { return 0; }
    }

    static class Circle extends Shape {
        double r;
        Circle(double r) { this.r = r; }
        @Override double getArea() { return Math.PI * r * r; }
        @Override double getPerimeter() { return 2 * Math.PI * r; }
    }

    static class Rectangle extends Shape {
        double length, width;
        Rectangle(double length, double width) { this.length = length; this.width = width; }
        @Override double getArea() { return length * width; }
        @Override double getPerimeter() { return 2 * (length + width); }
    }

    static class Triangle extends Shape {
        double a, b, c;   // three sides
        Triangle(double a, double b, double c) { this.a = a; this.b = b; this.c = c; }
        @Override double getPerimeter() { return a + b + c; }
        @Override double getArea() {
            double s = getPerimeter() / 2;   // Heron's formula
            return Math.sqrt(s * (s - a) * (s - b) * (s - c));
        }
    }

    public static void main(String[] args) {
        Shape[] shapes = {new Circle(4), new Rectangle(5, 3), new Triangle(3, 4, 5)};
        for (Shape s : shapes) {
            System.out.printf("%s -> Area: %.2f, Perimeter: %.2f%n",
                    s.getClass().getSimpleName(), s.getArea(), s.getPerimeter());
        }
    }
}
