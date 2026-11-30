package com.shravani.objects;

import java.util.ArrayList;

// Q14: School class with students, teachers, and classes
public class SchoolDemo {

    static class SchoolClass {
        String subject;
        String teacher;
        ArrayList<String> students = new ArrayList<>();

        SchoolClass(String subject, String teacher) {
            this.subject = subject;
            this.teacher = teacher;
        }

        public String toString() {
            return subject + " (Teacher: " + teacher + ", Students: " + students + ")";
        }
    }

    static class School {
        private ArrayList<String> students = new ArrayList<>();
        private ArrayList<String> teachers = new ArrayList<>();
        private ArrayList<SchoolClass> classes = new ArrayList<>();

        void addStudent(String name) { students.add(name); System.out.println("Student added: " + name); }
        void removeStudent(String name) {
            if (students.remove(name)) System.out.println("Student removed: " + name);
            else System.out.println("Student not found: " + name);
        }
        void addTeacher(String name) { teachers.add(name); System.out.println("Teacher added: " + name); }
        void removeTeacher(String name) {
            if (teachers.remove(name)) System.out.println("Teacher removed: " + name);
            else System.out.println("Teacher not found: " + name);
        }

        SchoolClass createClass(String subject, String teacher) {
            if (!teachers.contains(teacher)) {
                System.out.println("Cannot create class - " + teacher + " is not a teacher here");
                return null;
            }
            SchoolClass c = new SchoolClass(subject, teacher);
            classes.add(c);
            System.out.println("Class created: " + subject);
            return c;
        }

        void enroll(SchoolClass c, String student) {
            if (c != null && students.contains(student)) c.students.add(student);
        }

        void display() {
            System.out.println("Students: " + students);
            System.out.println("Teachers: " + teachers);
            System.out.println("Classes:");
            for (SchoolClass c : classes) System.out.println("  " + c);
        }
    }

    public static void main(String[] args) {
        School school = new School();
        school.addStudent("Rama");
        school.addStudent("Sita");
        school.addStudent("Lakshman");
        school.addTeacher("Mr. Sharma");
        school.addTeacher("Ms. Rao");

        SchoolClass maths = school.createClass("Maths", "Mr. Sharma");
        school.enroll(maths, "Rama");
        school.enroll(maths, "Sita");

        school.removeStudent("Lakshman");
        school.removeTeacher("Ms. Rao");
        school.display();
    }
}
