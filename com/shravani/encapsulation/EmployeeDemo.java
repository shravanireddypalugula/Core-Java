package com.shravani.encapsulation;

// Q4: Employee with private id, name and salary.
//     Getters and setters for id and name; the salary getter returns a formatted string.
public class EmployeeDemo {

    static class Employee {
        private int employee_id;
        private String employee_name;
        private double employee_salary;

        Employee(int id, String name, double salary) {
            this.employee_id = id;
            this.employee_name = name;
            this.employee_salary = salary;
        }

        public int getEmployeeId() { return employee_id; }
        public void setEmployeeId(int id) { this.employee_id = id; }

        public String getEmployeeName() { return employee_name; }
        public void setEmployeeName(String name) { this.employee_name = name; }

        // Only a getter for salary, and it returns formatted text instead of a number
        public String getEmployeeSalary() {
            return String.format("$%,.2f", employee_salary);
        }
    }

    public static void main(String[] args) {
        Employee e = new Employee(101, "Rama", 85000);
        System.out.println("ID: " + e.getEmployeeId() + ", Name: " + e.getEmployeeName()
                + ", Salary: " + e.getEmployeeSalary());

        e.setEmployeeId(202);
        e.setEmployeeName("Sita");
        System.out.println("ID: " + e.getEmployeeId() + ", Name: " + e.getEmployeeName()
                + ", Salary: " + e.getEmployeeSalary());
    }
}
