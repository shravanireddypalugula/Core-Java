package com.shravani.abstraction;

// Q5: Abstract class Employee with calculateSalary() and displayInfo(); Manager and Programmer
public class EmployeeDemo {

    static abstract class Employee {
        protected String name;
        protected double baseSalary;

        Employee(String name, double baseSalary) {
            this.name = name;
            this.baseSalary = baseSalary;
        }

        abstract double calculateSalary();
        abstract void displayInfo();
    }

    static class Manager extends Employee {
        private double bonus;
        Manager(String name, double baseSalary, double bonus) {
            super(name, baseSalary);
            this.bonus = bonus;
        }

        double calculateSalary() { return baseSalary + bonus; }

        void displayInfo() {
            System.out.println("Manager: " + name);
            System.out.println("  Base: " + baseSalary + " + Bonus: " + bonus + " = " + calculateSalary());
        }
    }

    static class Programmer extends Employee {
        private int overtimeHours;
        private double ratePerHour;
        Programmer(String name, double baseSalary, int overtimeHours, double ratePerHour) {
            super(name, baseSalary);
            this.overtimeHours = overtimeHours;
            this.ratePerHour = ratePerHour;
        }

        double calculateSalary() { return baseSalary + overtimeHours * ratePerHour; }

        void displayInfo() {
            System.out.println("Programmer: " + name);
            System.out.println("  Base: " + baseSalary + " + Overtime: " + overtimeHours + " hrs x "
                    + ratePerHour + " = " + calculateSalary());
        }
    }

    public static void main(String[] args) {
        Employee[] staff = {new Manager("Rama", 100000, 20000), new Programmer("Sita", 75000, 30, 60)};
        for (Employee e : staff) {
            e.displayInfo();
        }
    }
}
