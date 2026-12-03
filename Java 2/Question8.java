
package com.company;

import java.util.ArrayList;
import java.util.HashMap;

class Course {
    String code;
    String name;
    int capacity;

    Course(String code, String name, int capacity) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
    }
}

// Renamed Student to CourseStudent
class CourseStudent {
    String id;
    String name;

    CourseStudent(String id, String name) {
        this.id = id;
        this.name = name;
    }
}

class CourseRegistration {

    HashMap<String, Course> courses = new HashMap<>();

    HashMap<String, ArrayList<CourseStudent>> registrations =
            new HashMap<>();

    public void addCourse(Course c) {
        if (courses.containsKey(c.code)) {
            System.out.println("Course already exists");
            return;
        }

        courses.put(c.code, c);
        registrations.put(c.code, new ArrayList<CourseStudent>());

        System.out.println("Course added: " + c.name);
    }

    public void registerStudent(String code, CourseStudent s) {

        if (!courses.containsKey(code)) {
            System.out.println("Course not found");
            return;
        }

        ArrayList<CourseStudent> list = registrations.get(code);

        for (CourseStudent st : list) {
            if (st.id.equals(s.id)) {
                System.out.println("Student already registered");
                return;
            }
        }

        Course c = courses.get(code);

        if (list.size() >= c.capacity) {
            System.out.println("Course is full");
            return;
        }

        list.add(s);
        System.out.println(s.name + " registered successfully");
    }

    public void displayStudents(String code) {

        if (!courses.containsKey(code)) {
            System.out.println("Course not found");
            return;
        }

        System.out.println("Students in " +
                courses.get(code).name + ":");

        ArrayList<CourseStudent> list = registrations.get(code);

        for (CourseStudent s : list) {
            System.out.println(s.id + " - " + s.name);
        }
    }
}

public class Question8 {
    public static void main(String[] args) {

        CourseRegistration cr = new CourseRegistration();

        cr.addCourse(new Course("C101", "Java Programming", 2));
        cr.addCourse(new Course("C102", "Python Programming", 3));

        CourseStudent s1 = new CourseStudent("S101", "Aamir");
        CourseStudent s2 = new CourseStudent("S102", "Sara");
        CourseStudent s3 = new CourseStudent("S103", "Rahul");

        cr.registerStudent("C101", s1);
        cr.registerStudent("C101", s2);

        // Duplicate registration
        cr.registerStudent("C101", s1);

        // Course is already full
        cr.registerStudent("C101", s3);

        cr.registerStudent("C102", s3);

        System.out.println();

        cr.displayStudents("C101");
        cr.displayStudents("C102");
    }
}
