package com.shravani.interfaces;

// Q6: Drawable interface with draw(); Circle, Rectangle and Triangle draw themselves
public class DrawableDemo {

    interface Drawable {
        void draw();
    }

    static class Circle implements Drawable {
        public void draw() {
            System.out.println("Drawing a Circle:");
            System.out.println("   ***   ");
            System.out.println(" *     * ");
            System.out.println("*       *");
            System.out.println(" *     * ");
            System.out.println("   ***   ");
        }
    }

    static class Rectangle implements Drawable {
        public void draw() {
            System.out.println("Drawing a Rectangle:");
            System.out.println("**********");
            System.out.println("*        *");
            System.out.println("*        *");
            System.out.println("**********");
        }
    }

    static class Triangle implements Drawable {
        public void draw() {
            System.out.println("Drawing a Triangle:");
            System.out.println("    *");
            System.out.println("   * *");
            System.out.println("  *   *");
            System.out.println(" *******");
        }
    }

    public static void main(String[] args) {
        Drawable[] shapes = {new Circle(), new Rectangle(), new Triangle()};
        for (Drawable d : shapes) {
            d.draw();
            System.out.println();
        }
    }
}
