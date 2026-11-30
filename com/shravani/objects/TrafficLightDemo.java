package com.shravani.objects;

// Q8: TrafficLight class with color and duration; change color and check for red/green
public class TrafficLightDemo {

    static class TrafficLight {
        private String color;
        private int duration;   // in seconds

        TrafficLight(String color, int duration) {
            this.color = color;
            this.duration = duration;
        }

        void changeColor(String newColor, int newDuration) {
            color = newColor;
            duration = newDuration;
            System.out.println("Light changed to " + color + " for " + duration + " seconds");
        }

        boolean isRed() { return color.equalsIgnoreCase("Red"); }
        boolean isGreen() { return color.equalsIgnoreCase("Green"); }
    }

    public static void main(String[] args) {
        TrafficLight light = new TrafficLight("Red", 30);
        System.out.println("Is red? " + light.isRed() + ", Is green? " + light.isGreen());

        light.changeColor("Green", 45);
        System.out.println("Is red? " + light.isRed() + ", Is green? " + light.isGreen());

        light.changeColor("Yellow", 5);
        System.out.println("Is red? " + light.isRed() + ", Is green? " + light.isGreen());
    }
}
