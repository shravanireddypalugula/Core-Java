package com.shravani.employee;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// All 12 questions solved with ArrayList, for loops and if statements only.
public class EmployeeQueriesLoops {

    public static void main(String[] args) {
        List<Employee> empList = Employee.getEmployees();

        System.out.println("All employees:");
        for (Employee e : empList) System.out.println("  " + e);

        // Collect the department names once (no duplicates), sorted A-Z
        List<String> departments = new ArrayList<>();
        for (Employee e : empList) {
            if (!departments.contains(e.getDepName())) {
                departments.add(e.getDepName());
            }
        }
        Collections.sort(departments);

        // 1. Employee details in each department
        System.out.println("\n1. Employees in each department:");
        for (String dep : departments) {
            System.out.println("  " + dep + ":");
            for (Employee e : empList) {
                if (e.getDepName().equals(dep)) System.out.println("    " + e);
            }
        }

        // 2. Employee count in each department
        System.out.println("\n2. Employee count in each department:");
        for (String dep : departments) {
            int count = 0;
            for (Employee e : empList) {
                if (e.getDepName().equals(dep)) count++;
            }
            System.out.println("  " + dep + " = " + count);
        }

        // 3. Active and inactive employees
        System.out.println("\n3. Active employees:");
        for (Employee e : empList) {
            if (e.getStatus().equalsIgnoreCase("active")) System.out.println("    " + e.getEmpName());
        }
        System.out.println("   Inactive employees:");
        for (Employee e : empList) {
            if (e.getStatus().equalsIgnoreCase("inactive")) System.out.println("    " + e.getEmpName());
        }

        // 4. Max and min salary
        Employee maxEmp = empList.get(0), minEmp = empList.get(0);
        for (Employee e : empList) {
            if (e.getSalary() > maxEmp.getSalary()) maxEmp = e;
            if (e.getSalary() < minEmp.getSalary()) minEmp = e;
        }
        System.out.println("\n4. Max salary: " + maxEmp.getEmpName() + " = " + maxEmp.getSalary());
        System.out.println("   Min salary: " + minEmp.getEmpName() + " = " + minEmp.getSalary());

        // 5. Max salary in each department
        System.out.println("\n5. Max salary in each department:");
        for (String dep : departments) {
            Employee top = null;
            for (Employee e : empList) {
                if (e.getDepName().equals(dep) && (top == null || e.getSalary() > top.getSalary())) {
                    top = e;
                }
            }
            System.out.println("  " + dep + " = " + top.getEmpName() + " (" + top.getSalary() + ")");
        }

        // 6. Number of males and females
        int males = 0, females = 0;
        for (Employee e : empList) {
            if (e.getGender().equalsIgnoreCase("Male")) males++;
            else females++;
        }
        System.out.println("\n6. Males = " + males + ", Females = " + females);

        // 7. Average salary of males and females (whole organization)
        double maleTotal = 0, femaleTotal = 0;
        for (Employee e : empList) {
            if (e.getGender().equalsIgnoreCase("Male")) maleTotal += e.getSalary();
            else femaleTotal += e.getSalary();
        }
        System.out.printf("%n7. Average salary - Male: %.2f, Female: %.2f%n",
                maleTotal / males, femaleTotal / females);

        // 8. Males and females in each department
        System.out.println("\n8. Males and females in each department:");
        for (String dep : departments) {
            int m = 0, f = 0;
            for (Employee e : empList) {
                if (e.getDepName().equals(dep)) {
                    if (e.getGender().equalsIgnoreCase("Male")) m++;
                    else f++;
                }
            }
            System.out.println("  " + dep + ": Male = " + m + ", Female = " + f);
        }

        // 9. All employees sorted by name
        List<Employee> sorted = new ArrayList<>(empList);
        Collections.sort(sorted, (a, b) -> a.getEmpName().compareTo(b.getEmpName()));
        System.out.println("\n9. Employees sorted by name:");
        for (Employee e : sorted) System.out.println("    " + e);

        // 10. Total salary of each department
        System.out.println("\n10. Total salary of each department:");
        for (String dep : departments) {
            double total = 0;
            for (Employee e : empList) {
                if (e.getDepName().equals(dep)) total += e.getSalary();
            }
            System.out.println("  " + dep + " = " + total);
        }

        // 11. Total salary of all departments
        double grandTotal = 0;
        for (Employee e : empList) grandTotal += e.getSalary();
        System.out.println("\n11. Total salary of all departments = " + grandTotal);

        // 12. Average salary of each department
        System.out.println("\n12. Average salary of each department:");
        for (String dep : departments) {
            double total = 0;
            int count = 0;
            for (Employee e : empList) {
                if (e.getDepName().equals(dep)) {
                    total += e.getSalary();
                    count++;
                }
            }
            System.out.printf("  %s = %.2f%n", dep, total / count);
        }
    }
}
