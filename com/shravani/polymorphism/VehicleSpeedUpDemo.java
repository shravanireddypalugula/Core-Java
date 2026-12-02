package com.shravani.polymorphism;

// Q2: Vehicle with speedUp(); Car and Bicycle increase speed differently
public class VehicleSpeedUpDemo {

    static class Vehicle {
        protected int speed = 0;
        void speedUp() {
            speed = speed + 5;
            System.out.println("Vehicle speed: " + speed + " km/h");
        }
    }

    static class Car extends Vehicle {
        @Override
        void speedUp() {
            speed = speed + 20;
            System.out.println("Car accelerates. Speed: " + speed + " km/h");
        }
    }

    static class Bicycle extends Vehicle {
        @Override
        void speedUp() {
            speed = speed + 3;
            System.out.println("Bicycle pedals faster. Speed: " + speed + " km/h");
        }
    }

    public static void main(String[] args) {
        Vehicle car = new Car();
        Vehicle bike = new Bicycle();
        car.speedUp();
        car.speedUp();
        bike.speedUp();
        bike.speedUp();
    }
}
