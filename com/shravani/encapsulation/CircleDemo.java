package com.shravani.encapsulation;

// Q5: Circle with a private radius, getter and setter,
//     plus calculateArea() and calculatePerimeter() based on the current radius
public class CircleDemo {

    static class Circle {
        private double radius;

        public double getRadius() { return radius; }
        public void setRadius(double radius) {
            if (radius > 0) this.radius = radius;
            else System.out.println("Radius must be positive");
        }

        public double calculateArea() { return Math.PI * radius * radius; }
        public double calculatePerimeter() { return 2 * Math.PI * radius; }
    }

    public static void main(String[] args) {
        Circle c = new Circle();
        c.setRadius(7);
        System.out.printf("Radius: %.1f, Area: %.2f, Perimeter: %.2f%n",
                c.getRadius(), c.calculateArea(), c.calculatePerimeter());

        c.setRadius(10);
        System.out.printf("Radius: %.1f, Area: %.2f, Perimeter: %.2f%n",
                c.getRadius(), c.calculateArea(), c.calculatePerimeter());
    }
}
