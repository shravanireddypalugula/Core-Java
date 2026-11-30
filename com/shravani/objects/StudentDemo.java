package com.shravani.objects;

import java.util.ArrayList;

// Q10: Student class with name, grade, courses, and methods to add/remove courses
public class StudentDemo {

    static class Student {
        private String name;
        private int grade;
        private ArrayList<String> courses = new ArrayList<>();

        Student(String name, int grade) {
            this.name = name;
            this.grade = grade;
        }

        void addCourse(String course) {
            courses.add(course);
            System.out.println("Added course: " + course);
        }

        void removeCourse(String course) {
            if (courses.remove(course)) {
                System.out.println("Removed course: " + course);
            } else {
                System.out.println("Course not found: " + course);
            }
        }

        void display() {
            System.out.println(name + " (Grade " + grade + ") - Courses: " + courses);
        }
    }

    public static void main(String[] args) {
        Student s = new Student("Krishna", 10);
        s.addCourse("Maths");
        s.addCourse("Science");
        s.addCourse("English");
        s.display();
        s.removeCourse("Science");
        s.display();
    }
}
