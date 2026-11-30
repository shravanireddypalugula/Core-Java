package com.shravani.objects;

import java.time.LocalDate;
import java.time.Period;

// Q9: Employee class with name, salary, hire date, and a method to calculate years of service
public class EmployeeServiceDemo {

    static class Employee {
        private String name;
        private double salary;
        private LocalDate hireDate;

        Employee(String name, double salary, LocalDate hireDate) {
            this.name = name;
            this.salary = salary;
            this.hireDate = hireDate;
        }

        int getYearsOfService() {
            return Period.between(hireDate, LocalDate.now()).getYears();
        }

        void display() {
            System.out.println(name + " | Salary: " + salary + " | Hired: " + hireDate
                    + " | Years of service: " + getYearsOfService());
        }
    }

    public static void main(String[] args) {
        Employee e1 = new Employee("Rama", 90000, LocalDate.of(2016, 6, 15));
        Employee e2 = new Employee("Sita", 75000, LocalDate.of(2021, 1, 10));
        e1.display();
        e2.display();
    }
}
