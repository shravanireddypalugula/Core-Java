package com.shravani.encapsulation;

// Q6: Car with private company_name, model_name, year and mileage.
//     Getters and setters for company, model and year; only a getter for mileage (read-only).
public class CarDemo {

    static class Car {
        private String company_name;
        private String model_name;
        private int year;
        private double mileage;   // km per litre

        Car(String company, String model, int year, double mileage) {
            this.company_name = company;
            this.model_name = model;
            this.year = year;
            this.mileage = mileage;
        }

        public String getCompanyName() { return company_name; }
        public void setCompanyName(String company) { this.company_name = company; }

        public String getModelName() { return model_name; }
        public void setModelName(String model) { this.model_name = model; }

        public int getYear() { return year; }
        public void setYear(int year) { this.year = year; }

        // No setMileage() - mileage can be read but not changed from outside
        public double getMileage() { return mileage; }
    }

    public static void main(String[] args) {
        Car car = new Car("Toyota", "Corolla", 2022, 18.5);
        System.out.println(car.getYear() + " " + car.getCompanyName() + " " + car.getModelName()
                + " - Mileage: " + car.getMileage() + " km/l");

        car.setCompanyName("Honda");
        car.setModelName("City");
        car.setYear(2024);
        // car.setMileage(25);   // would not compile - there is no setter for mileage
        System.out.println(car.getYear() + " " + car.getCompanyName() + " " + car.getModelName()
                + " - Mileage: " + car.getMileage() + " km/l");
    }
}
