package com.shravani.objects;

// Q6: Employee class with name, job title, salary, and methods to calculate and update salary
public class EmployeeSalaryDemo {

    static class Employee {
        private String name;
        private String jobTitle;
        private double salary;

        Employee(String name, String jobTitle, double salary) {
            this.name = name;
            this.jobTitle = jobTitle;
            this.salary = salary;
        }

        double calculateYearlySalary() {
            return salary * 12;           // salary is stored per month
        }

        void updateSalary(double percentRaise) {
            salary = salary + salary * percentRaise / 100;
        }

        void display() {
            System.out.println(name + " (" + jobTitle + ") - Monthly: " + salary
                    + ", Yearly: " + calculateYearlySalary());
        }
    }

    public static void main(String[] args) {
        Employee e = new Employee("Shravani", "Java Developer", 8000);
        e.display();
        e.updateSalary(10);
        System.out.println("After a 10% raise:");
        e.display();
    }
}
