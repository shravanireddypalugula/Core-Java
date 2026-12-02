package com.shravani.inheritance;

import java.util.ArrayList;

// Q10: Employee hierarchy - Employee base class with Manager, Developer and Programmer.
//      Each has name, address, salary and job title, plus bonus, performance report and projects.
public class EmployeeHierarchyDemo {

    static class Employee {
        protected String name, address, jobTitle;
        protected double salary;
        protected ArrayList<String> projects = new ArrayList<>();

        Employee(String name, String address, double salary, String jobTitle) {
            this.name = name;
            this.address = address;
            this.salary = salary;
            this.jobTitle = jobTitle;
        }

        double calculateBonus() {
            return salary * 0.05;   // default 5%
        }

        String generatePerformanceReport() {
            return "Meets expectations";
        }

        void addProject(String project) { projects.add(project); }
        void removeProject(String project) { projects.remove(project); }

        void display() {
            System.out.println(name + " - " + jobTitle + " (" + address + ")");
            System.out.println("  Salary: " + salary + ", Bonus: " + calculateBonus());
            System.out.println("  Performance: " + generatePerformanceReport());
            System.out.println("  Projects: " + projects);
        }
    }

    static class Manager extends Employee {
        Manager(String name, String address, double salary) {
            super(name, address, salary, "Manager");
        }

        @Override
        double calculateBonus() { return salary * 0.15; }

        @Override
        String generatePerformanceReport() {
            return "Led " + projects.size() + " project(s) successfully";
        }
    }

    static class Developer extends Employee {
        Developer(String name, String address, double salary) {
            super(name, address, salary, "Developer");
        }

        @Override
        double calculateBonus() { return salary * 0.10; }

        @Override
        String generatePerformanceReport() {
            return "Delivered high-quality features on time";
        }
    }

    static class Programmer extends Employee {
        Programmer(String name, String address, double salary) {
            super(name, address, salary, "Programmer");
        }

        @Override
        double calculateBonus() { return salary * 0.08; }

        @Override
        String generatePerformanceReport() {
            return "Wrote clean, well-tested code";
        }
    }

    public static void main(String[] args) {
        Manager m = new Manager("Rama", "Hyderabad", 120000);
        Developer d = new Developer("Sita", "Bengaluru", 90000);
        Programmer p = new Programmer("Krishna", "Chennai", 70000);

        m.addProject("Payments Platform");
        m.addProject("Mobile App");
        d.addProject("Payments Platform");
        p.addProject("Mobile App");
        p.addProject("Internal Tools");
        p.removeProject("Internal Tools");

        Employee[] team = {m, d, p};
        for (Employee e : team) {
            e.display();
        }
    }
}
