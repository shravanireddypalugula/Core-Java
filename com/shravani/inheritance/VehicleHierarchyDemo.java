package com.shravani.inheritance;

// Q9: Vehicle hierarchy - Vehicle base class with Truck, Car and Motorcycle subclasses.
//     Each has make, model, year and fuel type, plus fuel efficiency, distance and max speed.
public class VehicleHierarchyDemo {

    static class Vehicle {
        protected String make, model, fuelType;
        protected int year;

        Vehicle(String make, String model, int year, String fuelType) {
            this.make = make;
            this.model = model;
            this.year = year;
            this.fuelType = fuelType;
        }

        double getFuelEfficiency() { return 0; }   // km per litre
        double getMaxSpeed() { return 0; }         // km/h

        double getDistanceTraveled(double fuelLitres) {
            return getFuelEfficiency() * fuelLitres;
        }

        void displayInfo() {
            System.out.println(year + " " + make + " " + model + " (" + fuelType + ")");
            System.out.println("  Fuel efficiency: " + getFuelEfficiency() + " km/l");
            System.out.println("  Distance on 40 litres: " + getDistanceTraveled(40) + " km");
            System.out.println("  Maximum speed: " + getMaxSpeed() + " km/h");
        }
    }

    static class Truck extends Vehicle {
        double loadTons;

        Truck(String make, String model, int year, String fuelType, double loadTons) {
            super(make, model, year, fuelType);
            this.loadTons = loadTons;
        }

        @Override
        double getFuelEfficiency() {
            return 8 - loadTons * 0.5;   // heavier load = lower efficiency
        }

        @Override
        double getMaxSpeed() { return 110; }
    }

    static class Car extends Vehicle {
        Car(String make, String model, int year, String fuelType) {
            super(make, model, year, fuelType);
        }

        @Override
        double getFuelEfficiency() {
            return fuelType.equalsIgnoreCase("Hybrid") ? 22 : 15;
        }

        @Override
        double getMaxSpeed() { return 190; }
    }

    static class Motorcycle extends Vehicle {
        Motorcycle(String make, String model, int year, String fuelType) {
            super(make, model, year, fuelType);
        }

        @Override
        double getFuelEfficiency() { return 40; }

        @Override
        double getMaxSpeed() { return 160; }
    }

    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Truck("Tata", "Prima", 2022, "Diesel", 4),
            new Car("Toyota", "Camry", 2024, "Hybrid"),
            new Motorcycle("Royal Enfield", "Classic 350", 2023, "Petrol")
        };
        for (Vehicle v : vehicles) {
            v.displayInfo();
        }
    }
}
