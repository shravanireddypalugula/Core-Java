package com.shravani.inheritance;

// Q7: Person with getFirstName() and getLastName(); Employee adds getEmployeeId()
//     and overrides getLastName() to include the job title
public class PersonEmployeeDemo {

    static class Person {
        protected String firstName;
        protected String lastName;

        Person(String firstName, String lastName) {
            this.firstName = firstName;
            this.lastName = lastName;
        }

        String getFirstName() { return firstName; }
        String getLastName() { return lastName; }
    }

    static class Employee extends Person {
        private int employeeId;
        private String jobTitle;

        Employee(String firstName, String lastName, int employeeId, String jobTitle) {
            super(firstName, lastName);
            this.employeeId = employeeId;
            this.jobTitle = jobTitle;
        }

        int getEmployeeId() { return employeeId; }

        @Override
        String getLastName() {
            return lastName + " (" + jobTitle + ")";
        }
    }

    public static void main(String[] args) {
        Person p = new Person("Rama", "Rao");
        Employee e = new Employee("Shravani", "Reddy", 1001, "Java Developer");

        System.out.println("Person: " + p.getFirstName() + " " + p.getLastName());
        System.out.println("Employee: " + e.getFirstName() + " " + e.getLastName());
        System.out.println("Employee ID: " + e.getEmployeeId());
    }
}
