
package com.company;

public class student_eligibility_custom_exception {

    static class InvalidAgeException extends Exception {

        InvalidAgeException(String message) {
            super(message);
        }
    }

    static class Student {
        String name;
        int age;

        Student(String name, int age) {
            this.name = name;
            this.age = age;
        }

        void checkEligibility() throws InvalidAgeException {

            if (age < 18) {
                throw new InvalidAgeException(
                        "Student is not eligible"
                );
            }

            System.out.println("Student is Eligible");
        }
    }

    public static void main(String[] args) {

        Student s1 = new Student("Rahul", 20);
        Student s2 = new Student("Aman", 16);

        try {
            System.out.println("Name: " + s1.name);
            s1.checkEligibility();

            System.out.println("\nName: " + s2.name);
            s2.checkEligibility();
        }

        catch (InvalidAgeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
