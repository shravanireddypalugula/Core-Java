package com.shravani.abstraction;

// Q12: Abstract class GeometricShape with area() and perimeter(); Triangle and Square
public class GeometricShapeDemo {

    static abstract class GeometricShape {
        abstract double area();
        abstract double perimeter();
    }

    static class Triangle extends GeometricShape {
        double a, b, c;
        Triangle(double a, double b, double c) { this.a = a; this.b = b; this.c = c; }
        double perimeter() { return a + b + c; }
        double area() {
            double s = perimeter() / 2;   // Heron's formula
            return Math.sqrt(s * (s - a) * (s - b) * (s - c));
        }
    }

    static class Square extends GeometricShape {
        double side;
        Square(double side) { this.side = side; }
        double area() { return side * side; }
        double perimeter() { return 4 * side; }
    }

    public static void main(String[] args) {
        GeometricShape[] shapes = {new Triangle(3, 4, 5), new Square(6)};
        for (GeometricShape g : shapes) {
            System.out.printf("%s -> Area: %.2f, Perimeter: %.2f%n",
                    g.getClass().getSimpleName(), g.area(), g.perimeter());
        }
    }
}
