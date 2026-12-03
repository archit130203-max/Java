
package com.company;

class Student {
    private int rollNumber;
    private String name;
    private double marks1, marks2, marks3;

    public Student(int rollNumber, String name,
                   double marks1, double marks2, double marks3) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.marks1 = marks1;
        this.marks2 = marks2;
        this.marks3 = marks3;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public String getName() {
        return name;
    }

    public double getMarks1() {
        return marks1;
    }

    public double getMarks2() {
        return marks2;
    }

    public double getMarks3() {
        return marks3;
    }

    public double calculateTotal() {
        return marks1 + marks2 + marks3;
    }

    public double calculatePercentage() {
        return (calculateTotal() / 300.0) * 100;
    }

    public String calculateGrade() {
        double p = calculatePercentage();

        if (p >= 90)
            return "A";
        else if (p >= 75)
            return "B";
        else if (p >= 60)
            return "C";
        else
            return "D";
    }

    public void display() {
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Name: " + name);
        System.out.println("Total Marks: " + calculateTotal() + " / 300");
        System.out.println("Percentage: " + calculatePercentage() + "%");
        System.out.println("Grade: " + calculateGrade());
    }
}

public class Question1 {
    public static void main(String[] args) {

        Student s = new Student(101, "Aamir", 85, 90, 80);

        s.display();
    }
}
