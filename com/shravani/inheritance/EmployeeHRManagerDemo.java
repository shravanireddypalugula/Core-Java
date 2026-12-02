package com.shravani.inheritance;

import java.util.ArrayList;

// Q4: Employee with work() and getSalary(); HRManager overrides work() and adds addEmployee()
public class EmployeeHRManagerDemo {

    static class Employee {
        protected String name;
        protected double salary;

        Employee(String name, double salary) {
            this.name = name;
            this.salary = salary;
        }

        void work() {
            System.out.println(name + " is working");
        }

        double getSalary() {
            return salary;
        }
    }

    static class HRManager extends Employee {
        private ArrayList<String> team = new ArrayList<>();

        HRManager(String name, double salary) {
            super(name, salary);   // calls the Employee constructor
        }

        @Override
        void work() {
            System.out.println(name + " is managing hiring and employee relations");
        }

        void addEmployee(String employeeName) {
            team.add(employeeName);
            System.out.println(name + " added a new employee: " + employeeName + " (team: " + team + ")");
        }
    }

    public static void main(String[] args) {
        Employee e = new Employee("Rama", 50000);
        HRManager hr = new HRManager("Sita", 75000);

        e.work();
        System.out.println("Salary: " + e.getSalary());

        hr.work();
        System.out.println("Salary: " + hr.getSalary());
        hr.addEmployee("Krishna");
        hr.addEmployee("Arjun");
    }
}
