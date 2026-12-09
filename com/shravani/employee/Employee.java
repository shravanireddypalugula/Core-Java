package com.shravani.employee;

import java.util.ArrayList;
import java.util.List;

// Employee class with empId, empName, depName, gender, status and salary.
// The constructor order follows the example in the question:
//   new Employee(101, "Lohith", "CSE", "Male", "active", 2000)
public class Employee {
    private int empId;
    private String empName;
    private String depName;
    private String gender;
    private String status;
    private double salary;

    public Employee(int empId, String empName, String depName, String gender, String status, double salary) {
        this.empId = empId;
        this.empName = empName;
        this.depName = depName;
        this.gender = gender;
        this.status = status;
        this.salary = salary;
    }

    public int getEmpId() { return empId; }
    public String getEmpName() { return empName; }
    public String getDepName() { return depName; }
    public String getGender() { return gender; }
    public String getStatus() { return status; }
    public double getSalary() { return salary; }

    @Override
    public String toString() {
        return empId + " | " + empName + " | " + depName + " | " + gender + " | " + status + " | " + salary;
    }

    // The 7 employee objects, added to an ArrayList (shared by both solution programs)
    public static List<Employee> getEmployees() {
        List<Employee> empList = new ArrayList<>();
        empList.add(new Employee(101, "Lohith", "CSE", "Male", "active", 2000));
        empList.add(new Employee(102, "Sankar", "EEE", "Male", "inactive", 25000));
        empList.add(new Employee(103, "Sankar1", "EEE", "Male", "inactive", 25000));
        empList.add(new Employee(104, "Priya", "CSE", "Female", "active", 32000));
        empList.add(new Employee(105, "Anitha", "ECE", "Female", "active", 28000));
        empList.add(new Employee(106, "Ravi", "ECE", "Male", "inactive", 22000));
        empList.add(new Employee(107, "Divya", "EEE", "Female", "active", 30000));
        return empList;
    }
}
