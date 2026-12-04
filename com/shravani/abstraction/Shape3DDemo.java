package com.shravani.abstraction;

// Q6: Abstract class Shape3D with calculateVolume() and calculateSurfaceArea(); Sphere and Cube
public class Shape3DDemo {

    static abstract class Shape3D {
        abstract double calculateVolume();
        abstract double calculateSurfaceArea();
    }

    static class Sphere extends Shape3D {
        double r;
        Sphere(double r) { this.r = r; }
        double calculateVolume() { return (4.0 / 3) * Math.PI * r * r * r; }
        double calculateSurfaceArea() { return 4 * Math.PI * r * r; }
    }

    static class Cube extends Shape3D {
        double side;
        Cube(double side) { this.side = side; }
        double calculateVolume() { return side * side * side; }
        double calculateSurfaceArea() { return 6 * side * side; }
    }

    public static void main(String[] args) {
        Shape3D[] shapes = {new Sphere(5), new Cube(4)};
        for (Shape3D s : shapes) {
            System.out.printf("%s -> Volume: %.2f, Surface area: %.2f%n",
                    s.getClass().getSimpleName(), s.calculateVolume(), s.calculateSurfaceArea());
        }
    }
}
