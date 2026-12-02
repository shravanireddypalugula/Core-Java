package com.shravani.encapsulation;

import java.util.ArrayList;

// Q7: Student with private student_id, student_name and grades.
//     Getters and setters for id and name; addGrade() adds a grade only if it is valid (0 to 100).
public class StudentDemo {

    static class Student {
        private int student_id;
        private String student_name;
        private ArrayList<Integer> grades = new ArrayList<>();

        public int getStudentId() { return student_id; }
        public void setStudentId(int id) { this.student_id = id; }

        public String getStudentName() { return student_name; }
        public void setStudentName(String name) { this.student_name = name; }

        public void addGrade(int grade) {
            if (grade < 0 || grade > 100) {
                System.out.println("Invalid grade: " + grade + " (must be between 0 and 100)");
            } else {
                grades.add(grade);
                System.out.println("Grade added: " + grade);
            }
        }

        // Return a copy so outside code can't change the real list
        public ArrayList<Integer> getGrades() { return new ArrayList<>(grades); }
    }

    public static void main(String[] args) {
        Student s = new Student();
        s.setStudentId(1);
        s.setStudentName("Krishna");

        s.addGrade(85);
        s.addGrade(92);
        s.addGrade(105);   // rejected
        s.addGrade(-10);   // rejected
        s.addGrade(78);

        System.out.println("Student " + s.getStudentId() + " - " + s.getStudentName()
                + " - Grades: " + s.getGrades());
    }
}
