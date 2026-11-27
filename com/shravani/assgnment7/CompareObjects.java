package com.shravani.assgnment7;

// Basic Q8: Compare two objects
// == checks if both variables point to the SAME object
// equals() (when overridden) checks if the objects have the SAME values
public class CompareObjects {

    static class Student {
        int id;
        String name;

        Student(int id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof Student)) return false;
            Student other = (Student) obj;
            return id == other.id && name.equals(other.name);
        }

        @Override
        public int hashCode() {
            return id * 31 + name.hashCode();
        }
    }

    public static void main(String[] args) {
        Student s1 = new Student(1, "Rama");
        Student s2 = new Student(1, "Rama");
        Student s3 = s1;

        System.out.println("s1 == s2 : " + (s1 == s2));          // false - different objects
        System.out.println("s1.equals(s2) : " + s1.equals(s2));  // true - same values
        System.out.println("s1 == s3 : " + (s1 == s3));          // true - same object
    }
}
