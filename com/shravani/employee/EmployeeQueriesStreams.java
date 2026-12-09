package com.shravani.employee;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;

// All 12 questions solved with Java 8 Streams - the style interviewers usually expect.
// groupingBy(...) puts employees into groups (like SQL GROUP BY);
// TreeMap::new keeps the departments sorted A-Z.
public class EmployeeQueriesStreams {

    public static void main(String[] args) {
        List<Employee> empList = Employee.getEmployees();

        // 1. Employee details in each department
        Map<String, List<Employee>> byDept = empList.stream()
                .collect(Collectors.groupingBy(Employee::getDepName, TreeMap::new, Collectors.toList()));
        System.out.println("1. Employees in each department:");
        byDept.forEach((dep, list) -> {
            System.out.println("  " + dep + ":");
            list.forEach(e -> System.out.println("    " + e));
        });

        // 2. Employee count in each department
        Map<String, Long> countByDept = empList.stream()
                .collect(Collectors.groupingBy(Employee::getDepName, TreeMap::new, Collectors.counting()));
        System.out.println("\n2. Employee count in each department: " + countByDept);

        // 3. Active and inactive employees
        Map<String, List<String>> byStatus = empList.stream()
                .collect(Collectors.groupingBy(Employee::getStatus, TreeMap::new,
                        Collectors.mapping(Employee::getEmpName, Collectors.toList())));
        System.out.println("\n3. Employees by status: " + byStatus);

        // 4. Max and min salary
        Optional<Employee> maxEmp = empList.stream().max(Comparator.comparingDouble(Employee::getSalary));
        Optional<Employee> minEmp = empList.stream().min(Comparator.comparingDouble(Employee::getSalary));
        System.out.println("\n4. Max salary: " + maxEmp.get().getEmpName() + " = " + maxEmp.get().getSalary());
        System.out.println("   Min salary: " + minEmp.get().getEmpName() + " = " + minEmp.get().getSalary());

        // 5. Max salary in each department
        Map<String, Optional<Employee>> maxByDept = empList.stream()
                .collect(Collectors.groupingBy(Employee::getDepName, TreeMap::new,
                        Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))));
        System.out.println("\n5. Max salary in each department:");
        maxByDept.forEach((dep, e) ->
                System.out.println("  " + dep + " = " + e.get().getEmpName() + " (" + e.get().getSalary() + ")"));

        // 6. Number of males and females
        Map<String, Long> genderCount = empList.stream()
                .collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
        System.out.println("\n6. Male/Female count: " + genderCount);

        // 7. Average salary of males and females
        Map<String, Double> avgByGender = empList.stream()
                .collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingDouble(Employee::getSalary)));
        System.out.println("\n7. Average salary by gender:");
        avgByGender.forEach((g, avg) -> System.out.printf("  %s = %.2f%n", g, avg));

        // 8. Males and females in each department (a group inside a group)
        Map<String, Map<String, Long>> genderByDept = empList.stream()
                .collect(Collectors.groupingBy(Employee::getDepName, TreeMap::new,
                        Collectors.groupingBy(Employee::getGender, Collectors.counting())));
        System.out.println("\n8. Gender count in each department: " + genderByDept);

        // 9. All employees sorted by name
        System.out.println("\n9. Employees sorted by name:");
        empList.stream()
                .sorted(Comparator.comparing(Employee::getEmpName))
                .forEach(e -> System.out.println("    " + e));

        // 10. Total salary of each department
        Map<String, Double> totalByDept = empList.stream()
                .collect(Collectors.groupingBy(Employee::getDepName, TreeMap::new,
                        Collectors.summingDouble(Employee::getSalary)));
        System.out.println("\n10. Total salary of each department: " + totalByDept);

        // 11. Total salary of all departments
        double grandTotal = empList.stream().mapToDouble(Employee::getSalary).sum();
        System.out.println("\n11. Total salary of all departments = " + grandTotal);

        // 12. Average salary of each department
        Map<String, Double> avgByDept = empList.stream()
                .collect(Collectors.groupingBy(Employee::getDepName, TreeMap::new,
                        Collectors.averagingDouble(Employee::getSalary)));
        System.out.println("\n12. Average salary of each department:");
        avgByDept.forEach((dep, avg) -> System.out.printf("  %s = %.2f%n", dep, avg));
    }
}
