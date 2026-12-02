package com.shravani.polymorphism;

// Q4: Employee with calculateSalary(); Manager and Programmer calculate it differently
public class EmployeeSalaryDemo {

    static class Employee {
        protected String name;
        protected double baseSalary;

        Employee(String name, double baseSalary) {
            this.name = name;
            this.baseSalary = baseSalary;
        }

        double calculateSalary() { return baseSalary; }
    }

    static class Manager extends Employee {
        double bonus;
        Manager(String name, double baseSalary, double bonus) {
            super(name, baseSalary);
            this.bonus = bonus;
        }
        @Override
        double calculateSalary() { return baseSalary + bonus; }
    }

    static class Programmer extends Employee {
        int overtimeHours;
        double hourlyRate;
        Programmer(String name, double baseSalary, int overtimeHours, double hourlyRate) {
            super(name, baseSalary);
            this.overtimeHours = overtimeHours;
            this.hourlyRate = hourlyRate;
        }
        @Override
        double calculateSalary() { return baseSalary + overtimeHours * hourlyRate; }
    }

    public static void main(String[] args) {
        Employee m = new Manager("Rama", 90000, 15000);
        Employee p = new Programmer("Sita", 70000, 40, 50);
        System.out.println("Manager " + m.name + " salary: " + m.calculateSalary());
        System.out.println("Programmer " + p.name + " salary: " + p.calculateSalary());
    }
}
